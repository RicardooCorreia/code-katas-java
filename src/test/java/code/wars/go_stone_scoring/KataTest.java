package code.wars.go_stone_scoring;

import code.wars.go_stone_scoring.Kata.GameScore;
import org.junit.jupiter.api.Test;

import static code.wars.go_stone_scoring.Kata.determineWinner;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

class KataTest {

    @Test
    void should_return_black_with_its_stone_count_when_black_has_more_stones() {
        // given
        char[][] board = {
                {'W', 'W', 'W', 'B', 'B', 'B'},
                {'W', 'W', 'W', 'W', 'B', 'B'},
                {'W', 'W', 'W', 'B', 'B', 'B'},
                {'W', 'X', 'W', 'B', 'B', 'B'},
                {'X', 'W', 'B', 'B', 'B', 'B'},
                {'W', 'W', 'B', 'X', 'B', 'X'}
        };

        // when
        GameScore result = determineWinner(board);

        // then
        assertThat(result).isEqualTo(new GameScore('B', 17));
    }

    @Test
    void should_return_white_with_its_stone_count_when_white_has_more_stones() {
        // given
        char[][] board = {
                {'B', 'B', 'B', 'W', 'W', 'W'},
                {'B', 'B', 'B', 'B', 'W', 'W'},
                {'B', 'B', 'B', 'W', 'W', 'W'},
                {'B', 'X', 'B', 'W', 'W', 'W'},
                {'X', 'B', 'W', 'W', 'W', 'W'},
                {'B', 'B', 'W', 'X', 'W', 'X'}
        };

        // when
        GameScore result = determineWinner(board);

        // then
        assertThat(result).isEqualTo(new GameScore('W', 17));
    }

    @Test
    void should_return_that_colour_with_count_one_when_board_has_a_single_stone() {
        // given
        char[][] board = {{'W'}};

        // when
        GameScore result = determineWinner(board);

        // then
        assertThat(result).isEqualTo(new GameScore('W', 1));
    }

    @Test
    void should_throw_when_game_score_outcome_is_not_supported() {
        // given
        char outcome = 'X';

        // when
        Throwable result = catchThrowable(() -> new GameScore(outcome, 0));

        // then
        assertThat(result)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unsupported outcome [X]");
    }
}
