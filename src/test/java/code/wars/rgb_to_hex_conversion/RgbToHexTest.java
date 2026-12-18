package code.wars.rgb_to_hex_conversion;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class RgbToHexTest {

    @Nested
    class Conversion {

        static Stream<Arguments> inRangeChannels() {
            return Stream.of(
                    Arguments.arguments(0, 0, 0, "000000"),
                    Arguments.arguments(1, 2, 3, "010203"),
                    Arguments.arguments(255, 255, 255, "FFFFFF"),
                    Arguments.arguments(254, 253, 252, "FEFDFC"),
                    Arguments.arguments(15, 16, 175, "0F10AF")
            );
        }

        @ParameterizedTest
        @MethodSource("inRangeChannels")
        void should_return_uppercase_two_digit_hex_per_channel_when_channels_are_in_range(
                // given
                int r,
                int g,
                int b,
                String expected
        ) {
            // when
            String result = RgbToHex.rgb(r, g, b);

            // then
            assertThat(result).isEqualTo(expected);
        }

        @Test
        void should_return_channels_in_red_green_blue_order_when_channels_differ() {
            // given
            int r = 148;
            int g = 0;
            int b = 211;

            // when
            String result = RgbToHex.rgb(r, g, b);

            // then
            assertThat(result).isEqualTo("9400D3");
        }
    }

    @Nested
    class Clamping {

        @Test
        void should_return_00_for_channel_when_channel_is_below_zero() {
            // given
            int r = -1;
            int g = 255;
            int b = 255;

            // when
            String result = RgbToHex.rgb(r, g, b);

            // then
            assertThat(result).isEqualTo("00FFFF");
        }

        @Test
        void should_return_ff_for_channel_when_channel_is_above_255() {
            // given
            int r = 0;
            int g = 0;
            int b = 256;

            // when
            String result = RgbToHex.rgb(r, g, b);

            // then
            assertThat(result).isEqualTo("0000FF");
        }

        @Test
        void should_clamp_each_channel_independently_when_channels_are_below_zero_and_above_255() {
            // given
            int r = -20;
            int g = 275;
            int b = 125;

            // when
            String result = RgbToHex.rgb(r, g, b);

            // then
            assertThat(result).isEqualTo("00FF7D");
        }
    }
}
