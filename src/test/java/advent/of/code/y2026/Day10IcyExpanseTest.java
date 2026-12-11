package advent.of.code.y2026;

import advent.of.code.InputReader;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day10IcyExpanseTest {

    private final Day10IcyExpanse subject = new Day10IcyExpanse();

    private static final String REGION_1 = """
            ###################
            #@#...#@....#@....#
            #.#.#.#.###.#.#####
            #...#.#.#.#.#.#...#
            #.#####.#.#.#.#.#.#
            #....S#...#S#...#S#
            ###################""";

    private static final String REGION_2 = """
            #########################
            #@..#.#@....#@..#.#@....#
            #.###.#.#####.#.#.#####.#
            #.....#.#...#.#.#.#.#...#
            #####.#.#.###.###.#.#.###
            #....S#....S#....S#....S#
            #########################""";

    private static final String REGION_3 = """
            #########################
            #@..#...#@....#.#@......#
            #.#.#.#.#.#####.#.#.#####
            #.#...#.#.#.....#.#.....#
            #.#######.#.###.#.#####.#
            #...#...#.#...#.#.#...#.#
            #.#.#.###.###.#.#.###.#.#
            #.#....S#.....#S#...#..S#
            #########################""";

    @Nested
    class Part1 {

        @Test
        void should_count_steps_of_single_robot_in_straight_corridor() {

            // given
            String region = """
                    ######
                    #@..S#
                    ######""";

            // when
            long result = subject.minimumInstructions(region);

            // then
            assertThat(result)
                    .isEqualTo(3L);
        }

        @Test
        void should_find_shortest_path_through_maze() {

            // given
            String region = """
                    ######
                    #@...#
                    #.####
                    #..S.#
                    ######""";

            // when
            long result = subject.minimumInstructions(region);

            // then
            assertThat(result)
                    .isEqualTo(4L);
        }

        @Test
        void should_sum_instructions_of_all_robots_in_first_region() {

            // when
            long result = subject.minimumInstructions(REGION_1);

            // then
            assertThat(result)
                    .isEqualTo(28L);
        }

        @Test
        void should_sum_instructions_of_all_robots_in_second_region() {

            // when
            long result = subject.minimumInstructions(REGION_2);

            // then
            assertThat(result)
                    .isEqualTo(36L);
        }

        @Test
        void should_sum_instructions_of_all_robots_in_third_region() {

            // when
            long result = subject.minimumInstructions(REGION_3);

            // then
            assertThat(result)
                    .isEqualTo(48L);
        }

        @Test
        void should_multiply_totals_of_all_regions_in_example() {

            // given
            String regions = REGION_1 + "\n\n" + REGION_2 + "\n\n" + REGION_3;

            // when
            long result = subject.minimumInstructions(regions);

            // then
            // 28 * 36 * 48
            assertThat(result)
                    .isEqualTo(48384L);
        }

        @Test
        void part_1_answer() {

            // given
            String regions = InputReader.read("advent-of-code-2026/day10/input.txt");

            // when
            long result = subject.minimumInstructions(regions);

            // then
            assertThat(result)
                    .isEqualTo(45164500992L);
        }
    }
}
