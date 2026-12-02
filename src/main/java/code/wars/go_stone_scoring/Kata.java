package code.wars.go_stone_scoring;

import java.util.List;

public class Kata {

    public static final char BLACK = 'B';
    public static final char WHITE = 'W';
    public static final char TIE = 'T';
    public static final List<Character> SUPPORTED_OUTCOMES = List.of(BLACK, WHITE, TIE);

    public static GameScore determineWinner(char[][] board) {

        int blackCount = 0, whiteCount = 0;
        for (char[] chars : board) {
            for (int i = 0; i < board[0].length; i++) {
                if (chars[i] == BLACK) {
                    blackCount++;
                } else if (chars[i] == WHITE) {
                    whiteCount++;
                }
            }
        }

        if (blackCount == whiteCount) {
            return new GameScore('T', blackCount);
        } else if (blackCount > whiteCount) {
            return new GameScore('B', blackCount);
        } else {
            return new GameScore('W', whiteCount);
        }
    }

    public record GameScore(char outcome, int count) {
        public GameScore {
            if (!SUPPORTED_OUTCOMES.contains(outcome)) {
                throw new IllegalArgumentException("Unsupported outcome [%s], supported values: [%s]".formatted(outcome, SUPPORTED_OUTCOMES));
            }
        }
    }
}