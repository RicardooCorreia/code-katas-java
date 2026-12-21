package code.wars.the_queen_on_the_chessboard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;

public class QueenOnChessboard {

    private static final int MIN_LINE = 1;
    private static final int MAX_LINE = 8;
    private static final char MIN_COLUMN = 'A';
    private static final int MAX_COLUMN = 'H';
    private static final Pattern PATTERN = Pattern.compile("[A-H][1-8]");

    public static List<String> availableMoves(String position) {

        if (position == null || position.isBlank() || !PATTERN.matcher(position).matches()) {
            return List.of();
        }

        char[] charArray = position.toCharArray();
        char column = charArray[0];
        int row = charArray[1] - '0';

        List<String> moves = new ArrayList<>();
        for (int i = MIN_LINE; i <= MAX_LINE; i++) {

            String move = column + String.valueOf(i);
            if (!move.equals(position)) {
                moves.add(move);
            }
        }

        for (int i = MIN_COLUMN; i <= MAX_COLUMN; i++) {

            String move = (char) i + String.valueOf(row);
            if (!move.equals(position)) {
                moves.add(move);
            }
        }

        for (int i = MIN_LINE; i <= MAX_LINE; i++) {
            int distance = Math.abs(i - row);
            if (distance == 0) {
                continue;
            }

            for (int diagonalColumn : new int[]{column - distance, column + distance}) {
                if (diagonalColumn >= MIN_COLUMN && diagonalColumn <= MAX_COLUMN) {
                    moves.add((char) diagonalColumn + String.valueOf(i));
                }
            }
        }

        moves.sort(Comparator.naturalOrder());
        return moves;
    }

}
