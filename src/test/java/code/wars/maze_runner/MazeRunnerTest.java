package code.wars.maze_runner;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class MazeRunnerTest {

    private static final int[][] SAMPLE_MAZE = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 3},
            {1, 0, 1, 0, 1, 0, 1},
            {0, 0, 1, 0, 0, 0, 1},
            {1, 0, 1, 0, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 2, 1, 0, 1, 0, 1}
    };

    @ParameterizedTest
    @ValueSource(strings = {"NNNNNEEEEE", "NNNNNEESSEENNE"})
    void should_return_finish_when_last_move_reaches_the_finish_point(String moves) {
        // given
        String[] directions = moves.split("");

        // when
        String result = MazeRunner.walk(SAMPLE_MAZE, directions);

        // then
        assertThat(result).isEqualTo("Finish");
    }

    @ParameterizedTest
    @ValueSource(strings = {"NNNNNEEEEEWW", "NNNNNEEEEEE"})
    void should_return_finish_when_moves_are_left_after_the_finish_point(String moves) {
        // given
        String[] directions = moves.split("");

        // when
        String result = MazeRunner.walk(SAMPLE_MAZE, directions);

        // then
        assertThat(result).isEqualTo("Finish");
    }

    @Test
    void should_return_finish_when_maze_has_another_size_and_start_point() {
        // given
        int[][] maze = {
                {3, 0, 0},
                {1, 1, 0},
                {2, 0, 0}
        };
        String[] directions = {"E", "E", "N", "N", "W", "W"};

        // when
        String result = MazeRunner.walk(maze, directions);

        // then
        assertThat(result).isEqualTo("Finish");
    }

    @ParameterizedTest
    @ValueSource(strings = {"NNNNNNN", "NEEEEEE", "E"})
    void should_return_dead_when_a_move_hits_a_wall(String moves) {
        // given
        String[] directions = moves.split("");

        // when
        String result = MazeRunner.walk(SAMPLE_MAZE, directions);

        // then
        assertThat(result).isEqualTo("Dead");
    }

    @Test
    void should_return_dead_when_a_wall_is_hit_before_the_finish_point() {
        // given
        String[] directions = "NNNNNNSEEEEE".split("");

        // when
        String result = MazeRunner.walk(SAMPLE_MAZE, directions);

        // then
        assertThat(result).isEqualTo("Dead");
    }

    @ParameterizedTest
    @ValueSource(strings = {"NNNWW", "NNNNNEESSSSSS"})
    void should_return_dead_when_a_move_leaves_the_sample_maze(String moves) {
        // given
        String[] directions = moves.split("");

        // when
        String result = MazeRunner.walk(SAMPLE_MAZE, directions);

        // then
        assertThat(result).isEqualTo("Dead");
    }

    @ParameterizedTest
    @ValueSource(strings = {"NN", "EE", "SS", "WW"})
    void should_return_dead_when_a_move_crosses_any_border(String moves) {
        // given
        int[][] maze = {
                {3, 0, 0},
                {0, 2, 0},
                {0, 0, 0}
        };
        String[] directions = moves.split("");

        // when
        String result = MazeRunner.walk(maze, directions);

        // then
        assertThat(result).isEqualTo("Dead");
    }

    @ParameterizedTest
    @ValueSource(strings = {"NEEEE", "N", "NS"})
    void should_return_lost_when_moves_end_inside_the_maze(String moves) {
        // given
        String[] directions = moves.split("");

        // when
        String result = MazeRunner.walk(SAMPLE_MAZE, directions);

        // then
        assertThat(result).isEqualTo("Lost");
    }

    @Test
    void should_return_lost_when_there_are_no_moves() {
        // given
        String[] directions = {};

        // when
        String result = MazeRunner.walk(SAMPLE_MAZE, directions);

        // then
        assertThat(result).isEqualTo("Lost");
    }
}
