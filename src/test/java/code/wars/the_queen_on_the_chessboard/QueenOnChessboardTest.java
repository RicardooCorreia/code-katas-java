package code.wars.the_queen_on_the_chessboard;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class QueenOnChessboardTest {

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "work?", "A10", "B0", "I1", "2"})
    void should_return_empty_list_when_position_is_invalid(
            // given
            String position) {

        // when
        List<String> result = QueenOnChessboard.availableMoves(position);

        // then
        assertThat(result).isEmpty();
    }

    @Test
    void should_return_sorted_moves_when_queen_is_on_bottom_left_corner() {
        // given
        String position = "A1";

        // when
        List<String> result = QueenOnChessboard.availableMoves(position);

        // then
        assertThat(result).containsExactly(
                "A2", "A3", "A4", "A5", "A6", "A7", "A8", "B1", "B2", "C1", "C3",
                "D1", "D4", "E1", "E5", "F1", "F6", "G1", "G7", "H1", "H8");
    }

    @Test
    void should_return_sorted_moves_when_queen_is_on_top_right_corner() {
        // given
        String position = "H8";

        // when
        List<String> result = QueenOnChessboard.availableMoves(position);

        // then
        assertThat(result).containsExactly(
                "A1", "A8", "B2", "B8", "C3", "C8", "D4", "D8", "E5", "E8", "F6",
                "F8", "G7", "G8", "H1", "H2", "H3", "H4", "H5", "H6", "H7");
    }

    @Test
    void should_return_sorted_moves_when_queen_is_in_the_middle_of_the_board() {
        // given
        String position = "C5";

        // when
        List<String> result = QueenOnChessboard.availableMoves(position);

        // then
        assertThat(result).containsExactly(
                "A3", "A5", "A7", "B4", "B5", "B6", "C1", "C2", "C3", "C4", "C6", "C7", "C8",
                "D4", "D5", "D6", "E3", "E5", "E7", "F2", "F5", "F8", "G1", "G5", "H5");
    }

    @Test
    void should_return_sorted_moves_when_queen_is_on_right_edge() {
        // given
        String position = "H3";

        // when
        List<String> result = QueenOnChessboard.availableMoves(position);

        // then
        assertThat(result).containsExactly(
                "A3", "B3", "C3", "C8", "D3", "D7", "E3", "E6", "F1", "F3", "F5",
                "G2", "G3", "G4", "H1", "H2", "H4", "H5", "H6", "H7", "H8");
    }
}
