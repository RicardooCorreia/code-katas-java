package code.wars.coloured_triangles;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class KataTest {

    public static Stream<Arguments> sampleRows() {

        return Stream.of(
                Arguments.arguments("GB", 'R'),
                Arguments.arguments("RRR", 'R'),
                Arguments.arguments("RGBG", 'B'),
                Arguments.arguments("RBRGBRB", 'G'),
                Arguments.arguments("RBRGBRBGGRRRBGBBBGG", 'G')
        );
    }

    public static Stream<Arguments> twoDifferentColours() {

        return Stream.of(
                Arguments.arguments("RG", 'B'),
                Arguments.arguments("GR", 'B'),
                Arguments.arguments("RB", 'G'),
                Arguments.arguments("BR", 'G'),
                Arguments.arguments("BG", 'R')
        );
    }

    @ParameterizedTest
    @MethodSource("sampleRows")
    void should_return_final_colour_when_row_is_a_sample_case(
            // given
            String row,
            char expected) {

        // when
        char result = Kata.triangle(row);

        // then
        assertThat(result).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("twoDifferentColours")
    void should_return_missing_colour_when_row_has_two_different_colours(
            // given
            String row,
            char expected) {

        // when
        char result = Kata.triangle(row);

        // then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void should_return_same_colour_when_row_has_two_equal_colours() {
        // given
        String row = "GG";

        // when
        char result = Kata.triangle(row);

        // then
        assertThat(result).isEqualTo('G');
    }

    @Test
    void should_return_the_colour_when_row_has_a_single_colour() {
        // given
        String row = "B";

        // when
        char result = Kata.triangle(row);

        // then
        assertThat(result).isEqualTo('B');
    }
}
