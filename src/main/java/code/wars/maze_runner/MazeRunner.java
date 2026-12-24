package code.wars.maze_runner;

public class MazeRunner {

    public static final String NORTH = "N";
    public static final String SOUTH = "S";
    public static final String EAST = "E";
    public static final String WEST = "W";
    public static final String DEAD_OUTCOME = "Dead";
    public static final String FINISH_OUTCOME = "Finish";
    public static final String LOST_OUTCOME = "Lost";
    public static final int WALL = 1;
    public static final int START = 2;
    public static final int FINISH = 3;

    public static String walk(int[][] maze, String[] directions) {

        for (int row = 0; row < maze.length; row++) {
            for (int col = 0; col < maze[row].length; col++) {
                if (maze[row][col] == START) {
                    return walk(maze, directions, row, col);
                }
            }
        }

        throw new IllegalArgumentException("Maze has no start");
    }

    private static String walk(int[][] maze, String[] directions, int startRow, int startCol) {

        int currentRow = startRow;
        int currentCol = startCol;
        for (String direction : directions) {
            switch (direction) {
                case NORTH -> currentRow--;
                case SOUTH -> currentRow++;
                case WEST -> currentCol--;
                case EAST -> currentCol++;
                default -> throw new IllegalArgumentException("Unknown direction: " + direction);
            }

            if (isOutOfBounds(currentRow, currentCol, maze) || maze[currentRow][currentCol] == WALL) {
                return DEAD_OUTCOME;
            } else if (maze[currentRow][currentCol] == FINISH) {
                return FINISH_OUTCOME;
            }
        }
        return LOST_OUTCOME;
    }

    private static boolean isOutOfBounds(int currentRow, int currentCol, int[][] maze) {
        return currentRow < 0 || currentCol < 0 || currentRow >= maze.length || currentCol >= maze[currentRow].length;
    }
}
