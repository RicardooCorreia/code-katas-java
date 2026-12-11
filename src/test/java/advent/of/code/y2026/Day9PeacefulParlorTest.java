package advent.of.code.y2026;

import advent.of.code.InputReader;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Function;

import static org.assertj.core.api.Assertions.assertThat;

class Day9PeacefulParlorTest {

    private final Day9PeacefulParlor subject = new Day9PeacefulParlor();

    @Nested
    class Part1 {

        @Test
        void should_deduce_traces_in_first_example() {

            // given
            // deduces to:
            //   F-7#F7
            //   L.....
            //   F..JF.
            //   L..7..
            //   F.....
            //   L-J#LJ
            List<String> mainboard = List.of(
                    "...#..",
                    "......",
                    "F...F.",
                    "L..7..",
                    "......",
                    "...#.."
            );

            // when
            long result = subject.printTime(mainboard);

            // then
            assertThat(result)
                    .isEqualTo(290521L);
        }

        @Test
        void should_sum_print_time_of_undamaged_mainboard() {

            // given
            List<String> mainboard = List.of(
                    "F-7",
                    "|#|",
                    "L-J"
            );

            // when
            long result = subject.printTime(mainboard);

            // then
            assertThat(result)
                    .isEqualTo(50104L);
        }

        @Test
        void should_deduce_every_trace_of_fully_damaged_2x3_board() {

            // given
            // only one loop fits: F-7 / L-J
            // F 5*1 + - 3*1001 + 7 7*2001 + L 11*2 + - 3*1002 + J 13*2002
            List<String> mainboard = List.of(
                    "...",
                    "..."
            );

            // when
            long result = subject.printTime(mainboard);

            // then
            assertThat(result)
                    .isEqualTo(46069L);
        }

        @Test
        void should_ignore_traces_that_cannot_be_deduced() {

            // given
            // corners are forced (F..7 / L..J); the middle could be - or a pair of corners
            List<String> mainboard = List.of(
                    "....",
                    "...."
            );

            // when
            long result = subject.printTime(mainboard);

            // then
            assertThat(result)
                    .isEqualTo(60060L);
        }

        @Test
        void should_deduce_traces_in_larger_example() {

            // given
            List<String> mainboard = List.of(
                    "..........",
                    ".|.F..|...",
                    "..|....-..",
                    "...L.F-..J",
                    "L...#...-.",
                    ".....-...|",
                    "..7#L..|..",
                    "|.........",
                    "..||..-.-.",
                    ".........."
            );

            // when
            long result = subject.printTime(mainboard);

            // then
            assertThat(result)
                    .isEqualTo(1853455L);
        }

        @Test
        void part_1_answer() {

            // given
            List<String> mainboard = InputReader.readLines("advent-of-code-2026/day9/input.txt", Function.identity());

            // when
            long result = subject.printTime(mainboard);

            // then
            assertThat(result)
                    .isEqualTo(8020142987L);
        }
    }
}
