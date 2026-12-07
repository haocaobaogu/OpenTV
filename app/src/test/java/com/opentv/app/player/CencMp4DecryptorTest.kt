package com.opentv.app.player

import com.opentv.app.core.drama.DramaPlaybackBundle
import com.opentv.app.core.drama.DramaStream
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test

class CencMp4DecryptorTest {

    @Test
    fun aesCtrXor_roundTripAndUnalignedSlicesMatchFullBuffer() {
        val key = CencLayout.decodeHexKey("00112233445566778899aabbccddeeff")
        val iv = byteArrayOf(
            0x01, 0x02, 0x03, 0x04,
            0x05, 0x06, 0x07, 0x08,
            0x00, 0x00, 0x00, 0x00,
            0x00, 0x00, 0x00, 0x00
        )
        val plaintext = ByteArray(64) { (it * 7 + 3).toByte() }
        val cipher = Aes128CtrCipher(key)

        // Encrypt full buffer starting at offset 0
        val encryptedFull = plaintext.copyOf()
        cipher.xor(encryptedFull, iv, start = 0, end = encryptedFull.size, keystreamOffset = 0)

        // Decrypt using unaligned slices (0..7, 7..16, 16..23, 23..64)
        val decryptedSliced = encryptedFull.copyOf()
        val cuts = intArrayOf(0, 7, 16, 23, 64)
        for (i in 0 until cuts.size - 1) {
            val s = cuts[i]
            val e = cuts[i + 1]
            cipher.xor(decryptedSliced, iv, start = s, end = e, keystreamOffset = s)
        }
        assertArrayEquals(plaintext, decryptedSliced)
    }

    @Test
    fun decodeHexKey_validAndInvalidInputs() {
        val valid = CencLayout.decodeHexKey("000102030405060708090a0b0c0d0e0f")
        assertEquals(16, valid.size)
        assertEquals(0x0f.toByte(), valid[15])

        assertThrows(Mp4StructureException::class.java) {
            CencLayout.decodeHexKey("short")
        }
        assertThrows(Mp4StructureException::class.java) {
            CencLayout.decodeHexKey("zzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzz")
        }
    }

    @Test
    fun dramaPlaybackBundle_bestStreamSelection() {
        val bytevc2Stream = DramaStream(
            definition = "1080p",
            codec = "bytevc2",
            width = 1080,
            height = 1920,
            url = "https://example.com/1080_b2.mp4"
        )
        val clear720 = DramaStream(
            definition = "720p",
            codec = "h264",
            width = 720,
            height = 1280,
            url = "https://example.com/720.mp4",
            protected = false
        )
        val enc1080 = DramaStream(
            definition = "1080p",
            codec = "h264",
            width = 1080,
            height = 1920,
            url = "https://example.com/1080_enc.mp4",
            protected = true,
            encryption = "cenc-aes-ctr"
        )

        // Prefers clear over protected and skips bytevc2
        val bundleWithClear = DramaPlaybackBundle(
            episodeId = "ep1",
            streams = listOf(bytevc2Stream, enc1080, clear720),
            contentKeyHex = "00112233445566778899aabbccddeeff"
        )
        assertEquals("720p", bundleWithClear.bestStream()?.definition)

        // Falls back to protected when key is available and no clear stream exists
        val bundleEncryptedOnly = DramaPlaybackBundle(
            episodeId = "ep2",
            streams = listOf(bytevc2Stream, enc1080),
            contentKeyHex = "00112233445566778899aabbccddeeff"
        )
        assertEquals("1080p", bundleEncryptedOnly.bestStream()?.definition)

        // Returns null when only encrypted stream exists without key
        val bundleNoKey = DramaPlaybackBundle(
            episodeId = "ep3",
            streams = listOf(bytevc2Stream, enc1080),
            contentKeyHex = ""
        )
        assertNull(bundleNoKey.bestStream())
    }
}
