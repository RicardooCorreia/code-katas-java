package advent.of.code.y2026;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class Day8WordPassTest {

    private final Day8WordPass subject = new Day8WordPass();

    @Nested
    class Part1 {

        @Test
        void should_find_password_in_example() {

            // given
            String seed = "abcde";

            // when
            String result = subject.password(seed, 60, 8);

            // then
            assertThat(result)
                    .isEqualTo("dceacbed");
        }

        @ParameterizedTest
        @CsvSource({
                "1, 5, abcde",      // the seed itself, no steps needed
                "6, 1, a",          // step 1: 1 letter from the 1st, reversed
                "7, 2, cb",         // step 2: 2 letters from the 2nd, reversed
                "9, 3, edc",        // step 3: 3 letters from the 3rd, reversed
                "64, 8, cbedeacc",  // ends on the last letter of step 11
        })
        void should_append_reversed_letters_on_each_step(
                // given
                int passwordStart, int passwordLength, String expected
        ) {

            // when
            String result = subject.password("abcde", passwordStart, passwordLength);

            // then
            assertThat(result)
                    .isEqualTo(expected);
        }

        @Test
        void should_extend_seed_shorter_than_the_letters_copied() {

            // given: ab -> aba -> abaab -> abaabbaa
            String seed = "ab";

            // when
            String result = subject.password(seed, 1, 8);

            // then
            assertThat(result)
                    .isEqualTo("abaabbaa");
        }

        @Test
        void part_1_answer() {

            // given
            String seed = "bckpswvt";

            // when
            String result = subject.password(seed, 1227, 16);

            // then
            assertThat(result)
                    .isEqualTo("pbbkcsppkvwspbtv");
        }
    }
}
