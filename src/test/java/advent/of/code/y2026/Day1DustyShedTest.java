package advent.of.code.y2026;

import org.junit.jupiter.api.Test;

import java.util.List;

import static advent.of.code.InputReader.readLines;
import static org.assertj.core.api.Assertions.assertThat;

class Day1DustyShedTest {

    private final Day1DustyShed subject = new Day1DustyShed();

    @Test
    void should_multiply_3_most_common_ids() {

        // given
        List<Long> ids = List.of(
                57L,
                57L,
                55L,
                57L,
                76L,
                78L,
                57L,
                45L,
                43L,
                78L,
                43L,
                76L,
                43L,
                78L,
                57L,
                45L,
                57L,
                76L,
                43L,
                43L,
                76L
        );

        // when
        long result = subject.threeMostCommonIdsMultiplied(ids);

        // then
        assertThat(result)
                .isEqualTo(186276);
    }

    @Test
    void part_1_answer() {

        // given
        List<Long> ids = readLines("advent-of-code-2026/day1/input.txt", Long::valueOf);

        // when
        long result = subject.threeMostCommonIdsMultiplied(ids);

        // then
        assertThat(result)
                .isEqualTo(76923790L);
    }

    @Test
    void should_multiply_3_least_common_ids() {

        // given
        List<Long> ids = List.of(
                57L,
                57L,
                55L,
                57L,
                76L,
                78L,
                57L,
                45L,
                43L,
                78L,
                43L,
                76L,
                43L,
                78L,
                57L,
                45L,
                57L,
                76L,
                43L,
                43L,
                76L
        );

        // when
        long result = subject.threeLeastCommonIdsMultiplied(ids);

        // then
        assertThat(result)
                .isEqualTo(193050);
    }

    @Test
    void part_2_answer() {

        // given
        List<Long> ids = readLines("advent-of-code-2026/day1/input.txt", Long::valueOf);

        // when
        long result = subject.threeLeastCommonIdsMultiplied(ids);

        // then
        assertThat(result)
                .isEqualTo(117046800L);
    }
}