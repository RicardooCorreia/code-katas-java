package advent.of.code.y2026;

import java.util.Arrays;

public class Day3FoggyForest {

    public long countSquares(String treeMap) {
        int squareCount = 0;
        char[][] field = Arrays.stream(treeMap.split(System.lineSeparator()))
                .map(String::toCharArray)
                .toArray(char[][]::new);

        for (int row = 0; row < field.length - 1; row++) {
            for (int col = 0; col < field[row].length - 1; col++) {
                if (hasTreeAt(field, row, col)) {
                    for (int i = 1; i < field.length - row; i++) {
                        if (hasTreeAt(field, row + i, col + i) &&
                                hasTreeAt(field, row + i, col) &&
                                hasTreeAt(field, row, col + i)) {
                            squareCount++;
                        }
                    }
                }
            }
        }

        return squareCount;
    }

    public long countSquaresIncludingRotated(String treeMap) {
        int squareCount = 0;
        char[][] field = Arrays.stream(treeMap.split(System.lineSeparator()))
                .map(String::toCharArray)
                .toArray(char[][]::new);

        for (int row = 0; row < field.length - 1; row++) {
            for (int col = 0; col < field[row].length - 1; col++) {
                if (hasTreeAt(field, row, col)) {
                    for (int depth = 1; depth < field.length - row; depth++) {
                        for (int rotationFactor = 0; rotationFactor < field.length; rotationFactor++) {
                            if (hasTreeAt(field, row + depth + rotationFactor, col + depth - rotationFactor) && // across
                                    hasTreeAt(field, row + depth, col - rotationFactor) && // below
                                    hasTreeAt(field, row + rotationFactor, col + depth)) { // to the right
                                squareCount++;
                            }
                        }
                    }
                }
            }
        }
        return squareCount;
    }

    private static boolean hasTreeAt(char[][] field, int row, int col) {

        if (row >= 0 && col >= 0 && row < field.length && col < field[row].length) {
            return field[row][col] == '#';
        }
        return false;
    }
}
