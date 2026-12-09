package advent.of.code.y2026;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day5RhythmicFactoryTest {

    private final Day5RhythmicFactory subject = new Day5RhythmicFactory();

    @Nested
    class Part1 {

        @Test
        void should_sum_all_reachable_numbers_for_example() {

            // given
            String buttons = "[9] [*9] [/2] [1->9] [oct] [bksp]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isEqualTo(4268L);
        }

        @Test
        void should_append_digits_replacing_initial_zero() {

            // given: 0, 3, 33, 333
            String buttons = "[3]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isEqualTo(369L);
        }

        @Test
        void should_multiply_displayed_value() {

            // given: 0, 3, 33 ([3][*11]), 333, 363 ([3][*11][*11] and [3][3][*11] both reach it, counted once)
            String buttons = "[3] [*11]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isEqualTo(732L);
        }

        @Test
        void should_keep_zero_when_multiplying_zero() {

            // given
            String buttons = "[*11]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isZero();
        }

        @Test
        void should_divide_displayed_value_rounding_down() {

            // given: 118 -> [/7] -> 16 -> [/7] -> 2
            String buttons = "[118] [/7]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isEqualTo(118269364L);
        }

        @Test
        void should_replace_all_digit_occurrences() {

            // given: 101 -> [1->8] -> 808
            String buttons = "[101] [1->8]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isEqualTo(102820020L);
        }

        @Test
        void should_replace_initial_zero() {

            // given: 0 -> [0->8] -> 8
            String buttons = "[0->8]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isEqualTo(8L);
        }

        @Test
        void should_convert_to_octal_digits() {

            // given: 123 -> [oct] -> 173 -> [oct] -> 255
            String buttons = "[123] [oct]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isEqualTo(123780283L);
        }

        @Test
        void should_remove_rightmost_digit() {

            // given: 26 -> [bksp] -> 2 -> [bksp] -> 0
            String buttons = "[26] [bksp]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isEqualTo(265768L);
        }

        @Test
        void should_keep_zero_when_removing_digit_from_zero() {

            // given
            String buttons = "[bksp]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isZero();
        }

        @Test
        void part_1_answer() {

            // given
            String buttons = "[/3] [7] [*9] [0->1] [9] [*6] [bksp] [1->9] [oct]";

            // when
            long result = subject.fancyMicrowave(buttons);

            // then
            assertThat(result)
                    .isEqualTo(23444L);
        }
    }

    @Nested
    class Part2 {

        @Test
        void should_sum_all_reachable_numbers_for_example_with_any_number_of_presses() {

            // given
            String buttons = "[9] [*9] [/2] [1->9] [oct] [bksp]";

            // when
            long result = subject.fancyMicrowavePart2(buttons);

            // then
            assertThat(result)
                    .isEqualTo(35332647L);
        }

        @Test
        void should_ignore_append_that_exceeds_four_digits() {

            // given: 0, 3, 33, 333, 3333 - appending to 3333 does nothing
            String buttons = "[3]";

            // when
            long result = subject.fancyMicrowavePart2(buttons);

            // then
            assertThat(result)
                    .isEqualTo(3702L);
        }

        @Test
        void should_ignore_multiply_that_exceeds_four_digits() {

            // given: 0, 4096, 8192 - [*2] on 8192 does nothing
            String buttons = "[4096] [*2]";

            // when
            long result = subject.fancyMicrowavePart2(buttons);

            // then
            assertThat(result)
                    .isEqualTo(12288L);
        }

        @Test
        void should_stop_when_dividing_finds_no_new_numbers() {

            // given: repeated division ends at 0, which is already seen
            String buttons = "[118] [/7]";

            // when
            long result = subject.fancyMicrowavePart2(buttons);

            // then
            assertThat(result)
                    .isEqualTo(9738L);
        }

        @Test
        void should_stop_when_replacing_finds_no_new_numbers() {

            // given: 0, 101, 808 - [1->8] on 808 leaves 808
            String buttons = "[101] [1->8]";

            // when
            long result = subject.fancyMicrowavePart2(buttons);

            // then
            assertThat(result)
                    .isEqualTo(909L);
        }

        @Test
        void should_ignore_octal_that_exceeds_four_digits() {

            // given
            String buttons = "[123] [oct]";

            // when
            long result = subject.fancyMicrowavePart2(buttons);

            // then
            assertThat(result)
                    .isEqualTo(16305L);
        }

        @Test
        void should_stop_when_backspace_finds_no_new_numbers() {

            // given
            String buttons = "[26] [bksp]";

            // when
            long result = subject.fancyMicrowavePart2(buttons);

            // then
            assertThat(result)
                    .isEqualTo(5612L);
        }

        @Test
        void part_2_answer() {

            // given
            String buttons = "[/3] [7] [*9] [0->1] [9] [*6] [bksp] [1->9] [oct]";

            // when
            long result = subject.fancyMicrowavePart2(buttons);

            // then
            // TODO: replace -1 with your answer once solved; the failure message shows the computed value
            assertThat(result)
                    .isEqualTo(40914088L);
        }
    }
}
