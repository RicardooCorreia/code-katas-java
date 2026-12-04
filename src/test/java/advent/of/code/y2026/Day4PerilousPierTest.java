package advent.of.code.y2026;

import advent.of.code.InputReader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class Day4PerilousPierTest {

    private final Day4PerilousPier subject = new Day4PerilousPier();

    @Test
    void should_sum_all_minimum_instructions() {

        // given
        String barcodes = """
                rgbrgbrgbr
                ?rv
                o??v???y
                ??bg?v??
                ??b?????
                ???
                """;

        // when
        int result = subject.minimumInstructions(barcodes);

        // then
        assertThat(result)
                .isEqualTo(16);
    }

    @ParameterizedTest
    @CsvSource({
            "rgbrgbrgbr, 3",
            "?rv, 2",
            "o??v???y, 5",
            "??bg?v??, 4",
            "??b?????, 1",
            "???, 1",
    })
    void should_calculate_minimum_instruction_for_single_barcode(
            // given
            String barcode, int expected
    ) {

        // when
        int result = subject.minimumInstructions(barcode);

        // then
        assertThat(result)
                .isEqualTo(expected);
    }

    @Test
    void part_1_answer() {

        // given
        String input = InputReader.read("advent-of-code-2026/day4/input.txt");

        // when
        int result = subject.minimumInstructions(input);

        // then
        assertThat(result)
                .isEqualTo(8119);
    }

    @Test
    void part_2_answer() {

        // given
        String input = InputReader.read("advent-of-code-2026/day4/input.txt").replaceAll(System.lineSeparator(), "");

        // when
        int result = subject.minimumInstructions(input);

        // then
        assertThat(result)
                .isEqualTo(1610);
    }
}