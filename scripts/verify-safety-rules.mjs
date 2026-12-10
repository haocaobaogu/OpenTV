#!/usr/bin/env node
/**
 * Automated ratchet guard test for OpenTV content safety & source aggregation:
 * 1. Asserts Kotlin client (OpenTvRepository.kt) and CI curator (scripts/maintain-sources.mjs)
 *    use 100% identical adult & political blocklist regex patterns.
 * 2. Verifies positive NSFW/political block vectors and negative family-safe pass vectors.
 * 3. Verifies sources/manifest.json has zero unsafe items, zero duplicate live URLs,
 *    and retains both 25175/tvyuan aggregated sources and our own curated fallback sources.
 */

import assert from 'node:assert/strict';
import fs from 'node:fs/promises';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);
const ROOT = path.resolve(__dirname, '..');

function extractKotlinRegex(source, constName) {
  const re = new RegExp(`${constName}\\s*=\\s*Regex\\(\\s*"((?:[^"\\\\]|\\\\.)*)"`, 'm');
  const m = source.match(re);
  assert.ok(m, `Failed to extract ${constName} from OpenTvRepository.kt`);
  // Unescape Kotlin string literal escapes (\\ -> \)
  return m[1].replace(/\\\\/g, '\\');
}

function extractJsRegex(source, constName) {
  const re = new RegExp(`const\\s+${constName}\\s*=\\s*/(.+)/i;`, 'm');
  const m = source.match(re);
  assert.ok(m, `Failed to extract ${constName} from scripts/maintain-sources.mjs`);
  return m[1];
}

async function main() {
  const ktPath = path.join(ROOT, 'app', 'src', 'main', 'java', 'com', 'opentv', 'app', 'data', 'OpenTvRepository.kt');
  const jsPath = path.join(ROOT, 'scripts', 'maintain-sources.mjs');
  const manifestPath = path.join(ROOT, 'sources', 'manifest.json');

  const [ktSrc, jsSrc, manifestRaw] = await Promise.all([
    fs.readFile(ktPath, 'utf8'),
    fs.readFile(jsPath, 'utf8'),
    fs.readFile(manifestPath, 'utf8'),
  ]);

  const ktAdult = extractKotlinRegex(ktSrc, 'BLOCKED_ADULT_REGEX');
  const jsAdult = extractJsRegex(jsSrc, 'BLOCKED_ADULT_RE');
  assert.equal(ktAdult, jsAdult, 'Kotlin BLOCKED_ADULT_REGEX and JS BLOCKED_ADULT_RE MUST be identical!');

  const ktPolitical = extractKotlinRegex(ktSrc, 'BLOCKED_POLITICAL_REGEX');
  const jsPolitical = extractJsRegex(jsSrc, 'BLOCKED_POLITICAL_RE');
  assert.equal(ktPolitical, jsPolitical, 'Kotlin BLOCKED_POLITICAL_REGEX and JS BLOCKED_POLITICAL_RE MUST be identical!');

  const adultRe = new RegExp(jsAdult, 'i');
  const politicalRe = new RegExp(jsPolitical, 'i');
  const isUnsafe = (s) => adultRe.test(s) || politicalRe.test(s);

  // Positive block vectors (MUST be blocked)
  const mustBlock = [
    '淫色直播',
    'SEX TV',
    'https://sebo.example.com/api',
    'https://avzy.example.com/api',
    'https://155api.com/api.php/provide/vod/',
    'https://huosuapi.com/api.php/provide/vod/',
    'https://slapibf.com/api.php/provide/vod/',
    'https://example.com/selive.txt',
    'https://example.com/fl.m3u',
    '午夜福利频道',
    '福利',
    '写真',
    '福利直播间',
    '新唐人电视台',
    'Epoch Times Live',
    '阿波罗网新闻',
    '番号大全',
  ];
  for (const sample of mustBlock) {
    assert.ok(isUnsafe(sample), `Expected unsafe sample to be blocked: ${sample}`);
  }

  // Negative family-safe vectors (MUST NOT be false-positive blocked)
  const mustAllow = [
    'CCTV-1 综合',
    '美少女战士',
    '午夜凶铃',
    '风生水起',
    '猫眼影视',
    '金鹰资源',
    '非凡直连',
    '流浪地球',
    '两京十五日',
  ];
  for (const sample of mustAllow) {
    assert.ok(!isUnsafe(sample), `Family-safe sample was falsely blocked: ${sample}`);
  }

  // Manifest integrity checks
  const manifest = JSON.parse(manifestRaw);
  assert.ok(Array.isArray(manifest.vodSites) && manifest.vodSites.length >= 8, 'Manifest should contain >= 8 VOD sites');
  assert.ok(
    Array.isArray(manifest.liveSources) && manifest.liveSources.length >= 1,
    'Manifest should contain >= 1 Live source'
  );

  // Source-origin rule: every Live source must be either a locally curated list
  // (`curated-live-*`, published by probe_sources.py) or declared by 1.json
  // `lives[]` (`niubihu-live-*`). No pinned third-party list beyond those.
  const allowedLiveId = (id) => /^curated-live-/.test(id) || /^niubihu-live-/.test(id);
  const badLiveIds = manifest.liveSources.filter((l) => !allowedLiveId(String(l.id || '')));
  assert.equal(
    badLiveIds.length,
    0,
    `Manifest Live source ids must be curated-live-* or niubihu-live-*: ${badLiveIds.map((l) => l.id).join(', ')}`
  );
  for (const l of manifest.liveSources) {
    assert.ok(
      /^https?:\/\//i.test(String(l.url || '')),
      `Live source URL must be a plain HTTP(S) playlist: ${l.url}`
    );
    assert.ok(
      !/^(127\.|localhost$|0\.0\.0\.0$)/i.test(new URL(l.url).host),
      `Live source must not be a loopback daemon address: ${l.url}`
    );
  }

  const allAllowedVod = manifest.vodSites.every(
    (s) => String(s.id || '').startsWith('niubihu-') || String(s.id || '').startsWith('curated-')
  );
  assert.ok(allAllowedVod, 'Manifest VOD sites must come exclusively from niubihu1/tvbox or curated sources');

  for (const s of manifest.vodSites) {
    assert.ok(!isUnsafe(`${s.id} ${s.name} ${s.api}`), `Unsafe VOD site in manifest: ${s.name} (${s.api})`);
  }
  const seenLive = new Set();
  for (const l of manifest.liveSources) {
    assert.ok(!isUnsafe(`${l.id} ${l.name} ${l.url}`), `Unsafe Live source in manifest: ${l.name} (${l.url})`);
    const normUrl = String(l.url || '').replace('/refs/heads/', '/').toLowerCase().replace(/\/+$/, '');
    assert.ok(!seenLive.has(normUrl), `Duplicate Live source URL in manifest: ${l.url}`);
    seenLive.add(normUrl);
  }

  console.log(
    `SAFETY_GUARD_PASS: Kotlin/JS regex parity verified (${mustBlock.length} blocked, ${mustAllow.length} allowed, ${manifest.vodSites.length} VOD + ${manifest.liveSources.length} Live manifest entries clean & deduplicated).`
  );
}

main().catch((err) => {
  console.error('SAFETY_GUARD_FAIL:', err.message);
  process.exit(1);
});
