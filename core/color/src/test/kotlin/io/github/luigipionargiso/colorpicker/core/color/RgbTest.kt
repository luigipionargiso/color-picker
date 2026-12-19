package io.github.luigipionargiso.colorpicker.core.color

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource

class RgbTest {
    @ParameterizedTest
    @CsvSource(
        // 'input', red, green, blue
        "'#FF8800', 255, 136, 0",
        "'FF8800', 255, 136, 0",
        "'#ff8800', 255, 136, 0",
        "'#F80', 255, 136, 0",
        "'#f80', 255, 136, 0",
        "' #FF8800 ', 255, 136, 0",
        "'#ffffff', 255, 255, 255",
        "'#000000', 0, 0, 0"
    )
    fun `fromHexOrNull parses valid codes`(hex: String, red: Int, green: Int, blue: Int) {
        assertThat(Rgb.fromHexOrNull(hex)).isEqualTo(Rgb(red, green, blue))
    }

    @ParameterizedTest
    @ValueSource(
        strings = [
            "", "#", "#FF880", "#FF88000",
            "#GG8800", "##FF8800", "FF 8800",
            "#FF880080",
            "#+F8800", "#-F8800"
        ]
    )
    fun `fromHexOrNull returns null with invalid codes`(hex: String) {
        assertThat(Rgb.fromHexOrNull(hex)).isNull()
    }

    @ParameterizedTest
    @CsvSource(
        "256, 0, 0",
        "-1, 0, 0",
        "0, 256, 0",
        "0, 0, -1"
    )
    fun `constructor does not succeed with illegal arguments`(red: Int, green: Int, blue: Int) {
        assertThrows<IllegalArgumentException> { Rgb(red, green, blue) }
    }

    @ParameterizedTest
    @CsvSource(
        // red, green, blue, hex
        "255, 136, 0, '#FF8800'",
        "0, 10, 255, '#000AFF'"
    )
    fun `toHex returns the correct Hex representation`(
        red: Int,
        green: Int,
        blue: Int,
        hex: String
    ) {
        assertThat(Rgb(red, green, blue).toHex()).isEqualTo(hex)
    }

    @ParameterizedTest
    @CsvSource(
        // red, green, blue
        "0, 0, 0",
        "255, 255, 255",
        "255, 136, 0",
        "1, 15, 16",
        "18, 52, 86"
    )
    fun `fromHexOrNull reads back what toHex writes`(red: Int, green: Int, blue: Int) {
        val color = Rgb(red, green, blue)

        assertThat(Rgb.fromHexOrNull(color.toHex())).isEqualTo(color)
    }
}
