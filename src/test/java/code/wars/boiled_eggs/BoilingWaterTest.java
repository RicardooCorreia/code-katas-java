package code.wars.boiled_eggs;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BoilingWaterTest {

    public static Stream<Arguments> sampleCases() {
        return Stream.of(
                Arguments.arguments(5, 5),
                Arguments.arguments(10, 10)
        );
    }

    public static Stream<Arguments> potCapacityBoundaries() {
        return Stream.of(
                Arguments.arguments(1, 5),
                Arguments.arguments(8, 5),
                Arguments.arguments(9, 10),
                Arguments.arguments(16, 10),
                Arguments.arguments(17, 15)
        );
    }

    @Test
    void should_return_zero_minutes_when_there_are_no_eggs() {
        // given
        int eggs = 0;

        // when
        int result = BoilingWater.cookingTime(eggs);

        // then
        assertThat(result).isZero();
    }

    @ParameterizedTest
    @MethodSource("sampleCases")
    void should_return_cooking_time_when_given_sample_egg_counts(int eggs, int expectedMinutes) {
        // given
        // eggs from sampleCases

        // when
        int result = BoilingWater.cookingTime(eggs);

        // then
        assertThat(result).isEqualTo(expectedMinutes);
    }

    @ParameterizedTest
    @MethodSource("potCapacityBoundaries")
    void should_add_five_minutes_per_batch_when_eggs_fill_or_overflow_the_pot(int eggs, int expectedMinutes) {
        // given
        // eggs from potCapacityBoundaries

        // when
        int result = BoilingWater.cookingTime(eggs);

        // then
        assertThat(result).isEqualTo(expectedMinutes);
    }
}
