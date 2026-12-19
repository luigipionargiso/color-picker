package io.github.luigipionargiso.colorpicker.core.color

/**
 * A color in the sRGB color space, with 8 bits per channel.
 *
 * @property red the red channel, from 0 to 255.
 * @property green the green channel, from 0 to 255.
 * @property blue the blue channel, from 0 to 255.
 * @throws IllegalArgumentException if a channel is outside 0..255.
 */
public data class Rgb(val red: Int, val green: Int, val blue: Int) {
    init {
        require(red in CHANNEL_RANGE) { "red must be in $CHANNEL_RANGE, was $red" }
        require(green in CHANNEL_RANGE) { "green must be in $CHANNEL_RANGE, was $green" }
        require(blue in CHANNEL_RANGE) { "blue must be in $CHANNEL_RANGE, was $blue" }
    }

    /**
     * Formats this color as a 6-digit HEX code with a leading `#` and uppercase digits,
     * e.g. `#FF8800`. [fromHexOrNull] reads it back.
     */
    public fun toHex(): String =
        listOf(red, green, blue).joinToString(separator = "", prefix = "#") { channel ->
            channel.toString(HEX_RADIX).padStart(2, '0').uppercase()
        }

    public companion object {
        private val CHANNEL_RANGE = 0..255
        private const val HEX_RADIX = 16
        private const val FULL_LENGTH = 6
        private const val SHORTHAND_LENGTH = 3
        private const val HEX_DIGITS = "0123456789abcdefABCDEF"

        /**
         * Parses a HEX color code, such as one typed by the user.
         *
         * Accepted formats:
         * - `RRGGBB`, e.g. `#FF8800`;
         * - the shorthand `RGB`, where each digit is doubled: `#F80` is `#FF8800`.
         *
         * The leading `#` is optional, letters can be upper- or lowercase, and whitespace
         * around the code is ignored. Codes with an alpha channel (`#RRGGBBAA`) are not supported.
         *
         * @param hex the text to parse.
         * @return the color, or `null` if [hex] is not a valid code.
         */
        public fun fromHexOrNull(hex: String): Rgb? {
            val digits = hex.trim().removePrefix("#")

            val fullDigits = when (digits.length) {
                FULL_LENGTH -> digits
                SHORTHAND_LENGTH -> digits.map { "$it$it" }.joinToString(separator = "")
                else -> return null
            }

            return if (fullDigits.all { it in HEX_DIGITS }) {
                val (red, green, blue) = fullDigits.chunked(2).map { it.toInt(HEX_RADIX) }
                Rgb(red, green, blue)
            } else {
                null
            }
        }
    }
}
