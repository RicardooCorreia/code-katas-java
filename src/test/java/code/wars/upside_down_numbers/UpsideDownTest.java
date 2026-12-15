package code.wars.upside_down_numbers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class UpsideDownTest {

    private final UpsideDown sol = new UpsideDown();

    public static Stream<Arguments> sampleRanges() {

        return Stream.of(
                Arguments.arguments(0, 10, 3),
                Arguments.arguments(10, 100, 4),
                Arguments.arguments(100, 1000, 12),
                Arguments.arguments(1000, 10000, 20),
                Arguments.arguments(10000, 15000, 6),
                Arguments.arguments(15000, 20000, 9),
                Arguments.arguments(60000, 70000, 15),
                Arguments.arguments(60000, 130000, 55)
        );
    }

    @ParameterizedTest
    @MethodSource("sampleRanges")
    void should_return_upside_down_count_when_range_is_a_sample_case(
            // given
            int x,
            int y,
            int expected) {

        // when
        int result = sol.solve(x, y);

        // then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void should_return_zero_when_range_is_empty() {
        // given
        int x = 8;
        int y = 8;

        // when
        int result = sol.solve(x, y);

        // then
        assertThat(result).isZero();
    }

    @Test
    void should_return_one_when_range_holds_only_zero() {
        // given
        int x = 0;
        int y = 1;

        // when
        int result = sol.solve(x, y);

        // then
        assertThat(result).isEqualTo(1);
    }

    @Test
    void should_exclude_upper_bound_when_it_is_upside_down() {
        // given
        int x = 1;
        int y = 8;

        // when
        int result = sol.solve(x, y);

        // then
        assertThat(result).isEqualTo(1);
    }

    @Test
    void should_return_zero_when_single_number_is_six() {
        // given
        int x = 6;
        int y = 7;

        // when
        int result = sol.solve(x, y);

        // then
        assertThat(result).isZero();
    }

    @Test
    void should_return_one_when_single_number_pairs_six_and_nine() {
        // given
        int x = 69;
        int y = 70;

        // when
        int result = sol.solve(x, y);

        // then
        assertThat(result).isEqualTo(1);
    }
}
