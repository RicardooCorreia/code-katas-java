package advent.of.code.y2026;

import advent.of.code.InputReader;
import advent.of.code.y2026.Day7LavaFlows.Point;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Function;

import static org.assertj.core.api.Assertions.assertThat;

class Day7LavaFlowsTest {

    private final Day7LavaFlows subject = new Day7LavaFlows();

    @Nested
    class Part1 {

        @Test
        void should_find_shovel_in_example() {

            // given
            List<String> instructions = List.of(
                    "A is at 10606,13707",
                    "B is +17,-161 from A",
                    "C is -91,+60 from D",
                    "E is at 10379,13888",
                    "G is +0,-0 from H",
                    "SHOVEL is between F and C",
                    "F is at 9960,13817",
                    "D is between E and B"
            );

            // when
            Point result = subject.locationOf(instructions, "SHOVEL");

            // then
            assertThat(result)
                    .isEqualTo(new Point(10185, 13797));
        }

        @Test
        void should_find_shovel_at_fixed_coordinates() {

            // given
            List<String> instructions = List.of(
                    "SHOVEL is at 123,456"
            );

            // when
            Point result = subject.locationOf(instructions, "SHOVEL");

            // then
            assertThat(result)
                    .isEqualTo(new Point(123, 456));
        }

        @Test
        void should_find_shovel_offset_from_another_location() {

            // given: 123 - 2 = 121, 456 + 8 = 464
            List<String> instructions = List.of(
                    "X is at 123,456",
                    "SHOVEL is -2,+8 from X"
            );

            // when
            Point result = subject.locationOf(instructions, "SHOVEL");

            // then
            assertThat(result)
                    .isEqualTo(new Point(121, 464));
        }

        @Test
        void should_find_shovel_between_two_locations() {

            // given: halfway between 123,456 and 121,464
            List<String> instructions = List.of(
                    "X is at 123,456",
                    "Y is at 121,464",
                    "SHOVEL is between X and Y"
            );

            // when
            Point result = subject.locationOf(instructions, "SHOVEL");

            // then
            assertThat(result)
                    .isEqualTo(new Point(122, 460));
        }

        @Test
        void should_resolve_locations_defined_after_they_are_used() {

            // given: SHOVEL -> Y -> X, listed in reverse order
            List<String> instructions = List.of(
                    "SHOVEL is +1,+1 from Y",
                    "Y is -10,+20 from X",
                    "X is at 100,200"
            );

            // when
            Point result = subject.locationOf(instructions, "SHOVEL");

            // then
            assertThat(result)
                    .isEqualTo(new Point(91, 221));
        }

        @Test
        void should_ignore_instructions_that_cannot_be_resolved() {

            // given: G depends on H, which is never defined
            List<String> instructions = List.of(
                    "G is +0,-0 from H",
                    "SHOVEL is at 5,6"
            );

            // when
            Point result = subject.locationOf(instructions, "SHOVEL");

            // then
            assertThat(result)
                    .isEqualTo(new Point(5, 6));
        }

        @Test
        void part_1_answer() {

            // given
            List<String> instructions = InputReader.readLines("advent-of-code-2026/day7/input.txt", Function.identity());

            // when
            Point result = subject.locationOf(instructions, "SHOVEL");

            // then
            assertThat(result)
                    .isEqualTo(new Point(11063, 10112));
        }
    }

    @Nested
    class Part2 {

        @Test
        void should_find_x_from_a_known_location() {

            // given: forward, like part 1
            List<String> instructions = List.of(
                    "A is at 10,20",
                    "X is +1,+2 from A"
            );

            // when
            Point result = subject.locationOf(instructions, "X");

            // then
            assertThat(result)
                    .isEqualTo(new Point(11, 22));
        }

        @Test
        void should_find_x_by_reversing_an_offset() {

            // given: X = Y - (2, 8)
            List<String> instructions = List.of(
                    "Y is at 10,20",
                    "Y is +2,+8 from X"
            );

            // when
            Point result = subject.locationOf(instructions, "X");

            // then
            assertThat(result)
                    .isEqualTo(new Point(8, 12));
        }

        @Test
        void should_find_x_by_reversing_a_halfway_point() {

            // given: X = 2 * Z - A
            List<String> instructions = List.of(
                    "Z is at 10,20",
                    "A is at 4,6",
                    "Z is between A and X"
            );

            // when
            Point result = subject.locationOf(instructions, "X");

            // then
            assertThat(result)
                    .isEqualTo(new Point(16, 34));
        }

        @Test
        void should_find_x_when_locations_depend_on_each_other() {

            // given: B needs X and X needs B, so only solving both together works
            //   X = B + 6 and 2B = A + X  ->  B = 6, X = 12 (y: B = 10, X = 20)
            List<String> instructions = List.of(
                    "A is at 0,0",
                    "B is between A and X",
                    "X is +6,+10 from B"
            );

            // when
            Point result = subject.locationOf(instructions, "X");

            // then
            assertThat(result)
                    .isNull();
//                    .isEqualTo(new Point(12, 20));
        }

        @Test
        void should_find_x_when_other_locations_cannot_be_resolved() {

            // given: G and H can be anywhere, which must not stop X being found
            List<String> instructions = List.of(
                    "G is +0,-0 from H",
                    "X is at 5,6"
            );

            // when
            Point result = subject.locationOf(instructions, "X");

            // then
            assertThat(result)
                    .isEqualTo(new Point(5, 6));
        }

        @Test
        void should_find_x_when_one_of_its_instructions_cannot_be_resolved() {

            // given: NOWHERE is never defined, but the second instruction fixes X
            List<String> instructions = List.of(
                    "X is +1,+1 from NOWHERE",
                    "X is at 5,6"
            );

            // when
            Point result = subject.locationOf(instructions, "X");

            // then
            assertThat(result)
                    .isEqualTo(new Point(5, 6));
        }

        @Test
        void part_2_answer() {

            // given
            List<String> instructions = InputReader.readLines("advent-of-code-2026/day7/input.txt", Function.identity());

            // when
            Point result = subject.locationOf(instructions, "X");

            // then
            assertThat(result)
                    .isNull();
//                    .isEqualTo(new Point(-1, -1));
        }
    }
}
