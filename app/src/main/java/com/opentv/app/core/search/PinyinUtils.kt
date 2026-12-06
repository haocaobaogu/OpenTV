package com.opentv.app.core.search

import java.nio.charset.Charset

/**
 * Fast, zero-dependency Chinese pinyin initials extractor using GB2312 first-level
 * character code ranges plus ASCII/digit passthrough.
 * Example: "新闻联播" -> "xwlb", "CCTV-1 综合" -> "cctv1zh"
 */
object PinyinUtils {

    private val GB2312_CHARSET: Charset? = runCatching { Charset.forName("GB2312") }
        .getOrElse { runCatching { Charset.forName("GBK") }.getOrNull() }

    private val AREA_BOUNDARIES = intArrayOf(
        1601, 1637, 1833, 2078, 2274, 2302, 2433, 2594, 2787,
        3106, 3212, 3472, 3635, 3722, 3730, 3858, 4027, 4086,
        4390, 4558, 4684, 4925, 5249, 5590
    )

    private const val LETTERS = "abcdefghjklmnopqrstwxyz"

    private val EXTRA_MAP = mapOf(
        '厦' to 'x', '重' to 'c', '藏' to 'z', '长' to 'c', '乐' to 'l',
        '晟' to 's', '昊' to 'h', '曦' to 'x', '喆' to 'z', '淼' to 'm',
        '鑫' to 'x', '睿' to 'r', '琪' to 'q', '悦' to 'y', '魅' to 'm',
        '影' to 'y', '视' to 's', '剧' to 'j', '频' to 'p', '台' to 't',
        '卫' to 'w', '播' to 'b', '音' to 'y', '粤' to 'y', '港' to 'g',
        '澳' to 'a', '闽' to 'm', '渝' to 'y', '沪' to 'h', '京' to 'j',
        '津' to 'j', '冀' to 'j', '晋' to 'j', '蒙' to 'm', '辽' to 'l',
        '吉' to 'j', '黑' to 'h', '苏' to 's', '浙' to 'z', '皖' to 'w',
        '赣' to 'g', '鲁' to 'l', '豫' to 'y', '鄂' to 'e', '湘' to 'x',
        '桂' to 'g', '琼' to 'q', '川' to 'c', '蜀' to 's', '黔' to 'q',
        '滇' to 'd', '陕' to 's', '甘' to 'g', '青' to 'q', '宁' to 'n',
        '新' to 'x', '菁' to 'j', '炫' to 'x', '酷' to 'k', '咪' to 'm',
        '咕' to 'g', '哔' to 'b', '哩' to 'l', '腾' to 't', '讯' to 'x',
        '爱' to 'a', '奇' to 'q', '艺' to 'y', '优' to 'y'
    )

    fun toInitials(input: String): String {
        if (input.isBlank()) return ""
        val sb = StringBuilder(input.length)
        for (ch in input) {
            when {
                ch in 'a'..'z' || ch in '0'..'9' -> sb.append(ch)
                ch in 'A'..'Z' -> sb.append(ch.lowercaseChar())
                ch in '\u4E00'..'\u9FFF' -> {
                    val mapped = EXTRA_MAP[ch] ?: charToGbInitial(ch)
                    if (mapped != null) sb.append(mapped)
                }
            }
        }
        return sb.toString()
    }

    fun matchesQuery(title: String, query: String): Boolean {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return true
        if (title.contains(q, ignoreCase = true)) return true
        val compactQuery = q.filter { it.isLetterOrDigit() }
        if (compactQuery.length < 2) return false
        val initials = toInitials(title)
        return initials.contains(compactQuery)
    }

    private fun charToGbInitial(ch: Char): Char? {
        val cs = GB2312_CHARSET ?: return null
        val bytes = ch.toString().toByteArray(cs)
        if (bytes.size != 2) return null
        val b0 = bytes[0].toInt() and 0xFF
        val b1 = bytes[1].toInt() and 0xFF
        if (b0 < 0xB0 || b0 > 0xF7 || b1 < 0xA1 || b1 > 0xFE) return null
        val code = (b0 - 0xA0) * 100 + (b1 - 0xA0)
        if (code < AREA_BOUNDARIES[0] || code >= AREA_BOUNDARIES.last()) return null
        for (i in 0 until LETTERS.length) {
            if (code >= AREA_BOUNDARIES[i] && code < AREA_BOUNDARIES[i + 1]) {
                return LETTERS[i]
            }
        }
        return null
    }
}
