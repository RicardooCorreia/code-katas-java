package advent.of.code.y2026;

import advent.of.code.InputReader;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static org.assertj.core.api.Assertions.assertThat;

class Day6ObscuredAirfieldTest {

    private final Day6ObscuredAirfield subject = new Day6ObscuredAirfield();

    //   4--9--2
    //   |  |  |
    //   1--6--5
    //   |  |  |
    //   3--8--7
    private static final List<String> EXAMPLE_MANUAL = List.of(
            "7-8",
            "6-9,8",
            "1-4,6",
            "5-7,6,2",
            "9-2,4",
            "3-1",
            "8-3"
    );

    @Nested
    class Part1 {

        @Test
        void should_find_center_light_of_example_grid() {

            // given
            //   4--9--2
            //   |  |  |
            //   1--6--5
            //   |  |  |
            //   3--8--7
            List<String> manual = List.of(
                    "7-8",
                    "6-9,8",
                    "1-4,6",
                    "5-7,6,2",
                    "9-2,4",
                    "3-1",
                    "8-3"
            );

            // when
            String result = subject.centerPoint(manual);

            // then
            assertThat(result)
                    .isEqualTo("6");
        }

        @Test
        void should_find_center_light_of_five_by_five_grid() {

            // given
            //   46--15--41--26--12
            //   10--19--52--47--40
            //   33--30--11--27--57
            //   22--36--16--44--28
            //   59--32--35--49--18
            List<String> manual = List.of(
                    "30-19,11,36",
                    "11-27,16",
                    "28-57,18",
                    "32-59",
                    "52-41,11",
                    "41-15,26",
                    "19-15,52",
                    "36-22,32",
                    "44-28",
                    "35-16,32,49",
                    "12-26,40",
                    "27-57,44",
                    "33-30",
                    "59-22",
                    "57-40",
                    "22-33",
                    "49-44,18",
                    "47-26,52,40,27",
                    "10-19,33",
                    "46-15,10",
                    "16-36,44"
            );

            // when
            String result = subject.centerPoint(manual);

            // then
            assertThat(result)
                    .isEqualTo("11");
        }

        @Test
        void part_1_answer() {

            // given
            List<String> manual = InputReader.readLines("advent-of-code-2026/day6/input.txt", Function.identity());

            // when
            String result = subject.centerPoint(manual);

            // then
            assertThat(result)
                    .isEqualTo("1313");
        }
    }

    @Nested
    class Part2 {

        @ParameterizedTest
        @CsvSource(delimiter = '|', value = {
                "4 | 10,20",
                "9 | 10,21",
                "2 | 10,22",
                "1 | 11,20",
                "6 | 11,21",
                "5 | 11,22",
                "3 | 12,20",
                "8 | 12,21",
                "7 | 12,22",
        })
        void should_place_every_light_of_example_grid(
                // given
                String light, String expected
        ) {

            Map<String, String> anchors = Map.of(
                    "1", "11,20",
                    "2", "10,22",
                    "3", "12,20"
            );

            // when
            String result = subject.coordinatesOf(EXAMPLE_MANUAL, anchors, light);

            // then
            assertThat(result)
                    .isEqualTo(expected);
        }

        @Test
        void should_place_light_when_grid_is_rotated() {

            // given: x = 50 - column, y = 5 + row
            Map<String, String> anchors = Map.of(
                    "1", "50,6",
                    "2", "48,5",
                    "3", "50,7"
            );

            // when
            String result = subject.coordinatesOf(EXAMPLE_MANUAL, anchors, "7");

            // then
            assertThat(result)
                    .isEqualTo("48,7");
        }

        @Test
        void should_place_light_when_grid_is_flipped() {

            // given: x = 10 + column, y = 20 + row (mirrored along the diagonal)
            Map<String, String> anchors = Map.of(
                    "1", "10,21",
                    "2", "12,20",
                    "3", "10,22"
            );

            // when
            String result = subject.coordinatesOf(EXAMPLE_MANUAL, anchors, "9");

            // then
            assertThat(result)
                    .isEqualTo("11,20");
        }

        @Test
        void part_2_answer() {

            // given
            List<String> manual = InputReader.readLines("advent-of-code-2026/day6/input.txt", Function.identity());
            Map<String, String> anchors = Map.of(
                    "1", "47,30",
                    "2", "29,59",
                    "3", "56,35"
            );

            // when
            String result = subject.coordinatesOf(manual, anchors, "2026");

            // then
            assertThat(result)
                    .isEqualTo("-1");
        }
    }
}
