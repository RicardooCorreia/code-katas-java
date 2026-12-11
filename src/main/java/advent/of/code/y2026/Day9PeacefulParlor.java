package advent.of.code.y2026;

import java.util.List;
import java.util.Map;

public class Day9PeacefulParlor {

    public static final char HORIZONTAL = '-';
    public static final char VERTICAL = '|';
    public static final char RIGHT_UP = 'L';
    public static final char RIGHT_DOWN = 'F';
    public static final char LEFT_UP = 'J';
    public static final char LEFT_DOWN = '7';
    public static final char OBSTRUCTION = '#';
    public static final char DAMAGED = '.';

    public static final Map<Character, Integer> VALUES = Map.of(
            VERTICAL, 2,
            HORIZONTAL, 3,
            RIGHT_DOWN, 5,
            LEFT_DOWN, 7,
            RIGHT_UP, 11,
            LEFT_UP, 13
    );

    public long printTime(List<String> mainboard) {

        char[][] board = createBoard(mainboard);
        int resolved;
        do {
            resolved = 0;
            for (int row = 0; row < board.length; row++) {
                for (int col = 0; col < board[row].length; col++) {
                    if (board[row][col] == DAMAGED) {
                        boolean isClosedAbove = isClosedAbove(row, col, board);
                        boolean isClosedBelow = isClosedBelow(row, col, board);
                        boolean isClosedLeft = isClosedLeft(row, col, board);
                        boolean isClosedRight = isClosedRight(row, col, board);

                        boolean canConnectAbove = canConnectAbove(row, col, board);
                        boolean canConnectBelow = canConnectBelow(row, col, board);
                        boolean canConnectLeft = canConnectLeft(row, col, board);
                        boolean canConnectRight = canConnectRight(row, col, board);

                        if (isClosedAbove && isClosedBelow && !isClosedLeft && !isClosedRight) {
                            board[row][col] = HORIZONTAL;
                            resolved++;
                        } else if (isClosedAbove && isClosedRight && !isClosedLeft && !isClosedBelow) {
                            board[row][col] = LEFT_DOWN;
                            resolved++;
                        } else if (isClosedAbove && isClosedLeft && !isClosedRight && !isClosedBelow) {
                            board[row][col] = RIGHT_DOWN;
                            resolved++;
                        } else if (isClosedBelow && isClosedRight && !isClosedAbove && !isClosedLeft) {
                            board[row][col] = LEFT_UP;
                            resolved++;
                        } else if (isClosedBelow && isClosedLeft && !isClosedAbove && !isClosedRight) {
                            board[row][col] = RIGHT_UP;
                            resolved++;
                        } else if (isClosedRight && isClosedLeft && !isClosedAbove && !isClosedBelow) {
                            board[row][col] = VERTICAL;
                            resolved++;
                        } else if (canConnectAbove && canConnectBelow) {
                            board[row][col] = VERTICAL;
                            resolved++;
                        } else if (canConnectAbove && canConnectLeft) {
                            board[row][col] = LEFT_UP;
                            resolved++;
                        } else if (canConnectAbove && canConnectRight) {
                            board[row][col] = RIGHT_UP;
                            resolved++;
                        } else if (canConnectBelow && canConnectLeft) {
                            board[row][col] = LEFT_DOWN;
                            resolved++;
                        } else if (canConnectBelow && canConnectRight) {
                            board[row][col] = RIGHT_DOWN;
                            resolved++;
                        } else if (canConnectLeft && canConnectRight) {
                            board[row][col] = HORIZONTAL;
                            resolved++;
                        }
                    }
                }
            }
        } while (resolved != 0);

        long total = 0L;
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                total += getPrintTime(board, row, col);
            }
        }
        return total;
    }

    private static long getPrintTime(char[][] board, int row, int col) {
        char symbol = board[row][col];
        int rowValue = row + 1;
        long colValue = col * 1000L;
        long factor = rowValue + colValue;
        return VALUES.getOrDefault(symbol, 0) * factor;
    }

    private boolean canConnectAbove(int row, int col, char[][] board) {
        if (row == 0) return false;
        char above = board[row - 1][col];
        return above == VERTICAL || above == LEFT_DOWN || above == RIGHT_DOWN;
    }

    private boolean canConnectBelow(int row, int col, char[][] board) {
        if (row == board.length - 1) return false;
        char below = board[row + 1][col];
        return below == VERTICAL || below == RIGHT_UP || below == LEFT_UP;
    }

    private boolean canConnectLeft(int row, int col, char[][] board) {
        if (col == 0) return false;
        char left = board[row][col - 1];
        return left == HORIZONTAL || left == RIGHT_UP || left == RIGHT_DOWN;
    }

    private boolean canConnectRight(int row, int col, char[][] board) {
        if (col == board[row].length - 1) return false;
        char right = board[row][col + 1];
        return right == HORIZONTAL || right == LEFT_UP || right == LEFT_DOWN;
    }

    private boolean isClosedAbove(int row, int col, char[][] board) {

        if (row == 0) return true;
        char above = board[row - 1][col];
        return above == RIGHT_UP || above == LEFT_UP || above == HORIZONTAL || above == OBSTRUCTION;
    }

    private boolean isClosedBelow(int row, int col, char[][] board) {

        if (row == board.length - 1) return true;
        char below = board[row + 1][col];
        return below == LEFT_DOWN || below == RIGHT_DOWN || below == HORIZONTAL || below == OBSTRUCTION;
    }

    private boolean isClosedLeft(int row, int col, char[][] board) {

        if (col == 0) return true;
        char left = board[row][col - 1];
        return left == LEFT_DOWN || left == LEFT_UP || left == VERTICAL || left == OBSTRUCTION;
    }

    private boolean isClosedRight(int row, int col, char[][] board) {

        if (col == board[row].length - 1) return true;
        char right = board[row][col + 1];
        return right == RIGHT_UP || right == RIGHT_DOWN || right == VERTICAL || right == OBSTRUCTION;
    }

    private static char[][] createBoard(List<String> mainboard) {
        char[][] board = new char[mainboard.size()][mainboard.get(0).length()];
        for (int i = 0; i < mainboard.size(); i++) {
            board[i] = mainboard.get(i).toCharArray();
        }
        return board;
    }
}
