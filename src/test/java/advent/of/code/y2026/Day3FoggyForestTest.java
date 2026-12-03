package advent.of.code.y2026;

import advent.of.code.InputReader;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class Day3FoggyForestTest {

    private final Day3FoggyForest subject = new Day3FoggyForest();

    @Nested
    class Part1 {

        @ParameterizedTest
        @ValueSource(strings = {
                """
                        #...#
                        .....
                        .....
                        .....
                        #...#
                        """,
                """
                        .#..#
                        .....
                        .....
                        .#..#
                        .....
                        """,
                """
                        .....
                        .....
                        .##..
                        .##..
                        .....
                        """,
                """
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                        """
        })
        void should_count_1_square(
                // given
                String treeMap
        ) {

            // when
            long result = subject.countSquares(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(1);
        }

        @ParameterizedTest
        @ValueSource(strings = {
                """
                        #..#
                        .##.
                        .##.
                        #..#
                        """,
                """
                        #...#
                        .....
                        ..#.#
                        .....
                        #.#.#
                        """,
                """
                        #...#..
                        .......
                        ..#...#
                        .......
                        #...#..
                        .......
                        ..#...#
                        """,
                """
                        .##..
                        .##.#
                        .....
                        #.##.
                        ..##.
                        """
        })
        void should_count_2_square(
                // given
                String treeMap
        ) {

            // when
            long result = subject.countSquares(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(2);
        }

        @Test
        void should_count_5_squares() {

            // given
            String treeMap = """
                    #.#.#
                    .....
                    #.#.#
                    .....
                    #.#.#
                    """;

            // when
            long result = subject.countSquares(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(5);
        }

        @Test
        void should_count_30_squares() {

            // given
            String treeMap = """
                    #####
                    #####
                    #####
                    #####
                    #####
                    """;

            // when
            long result = subject.countSquares(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(30);
        }

        @Test
        void part_1_answer() {

            // given
            String treeMap = InputReader.read("advent-of-code-2026/day3/input.txt");

            // when
            long result = subject.countSquares(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(298);
        }
    }

    @Nested
    class Part2 {

        @ParameterizedTest
        @ValueSource(strings = {
                """
                        #...#
                        .....
                        .....
                        .....
                        #...#
                        """,
                """
                        .#...
                        ....#
                        .....
                        #....
                        ...#.
                        """,
                """
                        ..#..
                        .....
                        #...#
                        .....
                        ..#..
                        """,
                """
                        ....#..
                        .......
                        #......
                        .......
                        ......#
                        .......
                        ..#....
                        """
        })
        void should_count_1_square(
                // given
                String treeMap
        ) {

            // when
            long result = subject.countSquaresIncludingRotated(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(1);
        }

        @ParameterizedTest
        @ValueSource(strings = {
                """
                        #..#..#
                        .......
                        .......
                        #..#..#
                        .......
                        .......
                        #..#..#
                        """,
                """
                        ..#....
                        ....#..
                        .#....#
                        ...#...
                        #....#.
                        ..#....
                        ....#..
                        """
        })
        void should_count_6_square(
                // given
                String treeMap
        ) {

            // when
            long result = subject.countSquaresIncludingRotated(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(6);
        }

        @Test
        void should_count_5_squares() {

            // given
            String treeMap = """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#
                    """;

            // when
            long result = subject.countSquaresIncludingRotated(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(5);
        }

        @Test
        void should_count_196_squares() {

            // given
            String treeMap = """
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    """;

            // when
            long result = subject.countSquaresIncludingRotated(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(196);
        }

        @Test
        void part_2_answer() {

            // given
            String treeMap = InputReader.read("advent-of-code-2026/day3/input.txt");

            // when
            long result = subject.countSquaresIncludingRotated(treeMap);

            // then
            assertThat(result)
                    .isEqualTo(5);
        }
    }
}