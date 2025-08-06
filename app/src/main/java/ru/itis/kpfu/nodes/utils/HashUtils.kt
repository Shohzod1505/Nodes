package ru.itis.kpfu.nodes.utils

import org.bouncycastle.jcajce.provider.digest.Keccak
import org.bouncycastle.util.encoders.Hex

/**
 * Утилиты для генерации хэша Keccak-256 и получения последних 20 байт.
 */
object HashUtils {

    /**
     * Вычисляет Keccak-256 хэш и возвращает последние 20 байт в hex-строке.
     *
     * @param input данные для хэширования.
     * @return hex строка последних 20 байт хэша (Ethereum style).
     */
    fun keccak256Last20Bytes(input: ByteArray): String {
        val digest = Keccak.Digest256()
        val hash = digest.digest(input)
        val last20 = hash.takeLast(20).toByteArray()
        return Hex.toHexString(last20)
    }
}
