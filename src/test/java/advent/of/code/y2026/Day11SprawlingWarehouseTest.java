package advent.of.code.y2026;

import advent.of.code.InputReader;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.function.Function;

import static org.assertj.core.api.Assertions.assertThat;

class Day11SprawlingWarehouseTest {

    private final Day11SprawlingWarehouse subject = new Day11SprawlingWarehouse();

    @Nested
    class Part1 {

        @Test
        void should_find_location_in_example() {

            // given
            List<String> program = List.of(
                    "acc = acc + 48 if acc < 460",
                    "acc = 1538 - acc",
                    "acc = 2109 - acc if acc > 1055",
                    "acc = acc + 513",
                    "acc = acc + -8 if acc > 1554",
                    "acc = 3937 - acc",
                    "acc = 4773 - acc if acc > 2385",
                    "acc = acc + 1 if acc > 2380",
                    "acc = 4765 - acc if acc < 2382",
                    "acc = acc + -1 if acc < 2384",
                    "acc = 4769 - acc if acc < 2385",
                    "acc = acc + -359"
            );

            // when
            long result = subject.locationOf(program, 2026);

            // then
            assertThat(result)
                    .isEqualTo(3545L);
        }

        @ParameterizedTest
        @CsvSource(delimiter = '|', value = {
                // instruction                  | start | expected
                "acc = acc + 7                  | 11    | 18",
                "acc = acc + -3                 | 11    | 8",
                "acc = 93 - acc                 | 8     | 85",
                "acc = 1538 - acc               | 2026  | -488",
                "acc = acc + 10 if acc < 100    | 90    | 100",
                "acc = acc + 10 if acc < 100    | 100   | 100",
                "acc = acc + 10 if acc > 100    | 100   | 100",
                "acc = acc + 10 if acc > 100    | 101   | 111",
                "acc = 50 - acc if acc < 0      | -5    | 55",
                "acc = 50 - acc if acc > -10    | -5    | 55",
                "acc = 50 - acc if acc > -10    | -20   | -20",
                "acc = acc + 1 if acc < -10     | -11   | -10"
        })
        void should_run_single_instruction(String instruction, long start, long expected) {

            // given
            List<String> program = List.of(instruction);

            // when
            long result = subject.locationOf(program, start);

            // then
            assertThat(result)
                    .isEqualTo(expected);
        }

        @Test
        void should_check_condition_against_current_accumulator() {

            // given
            // first run: 90 < 100 -> 100; second run: 100 < 100 is false -> stays 100
            List<String> program = List.of(
                    "acc = acc + 10 if acc < 100",
                    "acc = acc + 10 if acc < 100"
            );

            // when
            long result = subject.locationOf(program, 90);

            // then
            assertThat(result)
                    .isEqualTo(100L);
        }

        @Test
        void part_1_answer() {

            // given
            List<String> program = InputReader.readLines("advent-of-code-2026/day11/input.txt", Function.identity());

            // when
            long result = subject.locationOf(program, 2026);

            // then
            assertThat(result)
                    .isEqualTo(5477127L);
        }
    }
}
