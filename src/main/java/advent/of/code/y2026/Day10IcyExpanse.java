package advent.of.code.y2026;

import java.util.*;

public class Day10IcyExpanse {

    public long minimumInstructions(String regions) {

        return Arrays.stream(regions.split("\n\n"))
                .map(this::buildRegion)
                .mapToLong(this::getRegionInstructions)
                .reduce(1, (a, b) -> a * b);
    }

    private long getRegionInstructions(char[][] grid) {
        long totalInstructions = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {

                char target = grid[row][col];
                if (target == '@') { // is robot?
                    totalInstructions = totalInstructions + instructionsToShelter(row, col, grid);
                }
            }
        }
        return totalInstructions;
    }

    private char[][] buildRegion(String regions) {
        String[] lines = regions.split("\n");
        return Arrays.stream(lines)
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    private int instructionsToShelter(int row, int col, char[][] grid) {
        int instructions = 0;
        Queue<Point> pointsToSearch = new ArrayDeque<>();
        pointsToSearch.add(new Point(row, col));
        Set<Point> visited = new HashSet<>();
        while (!pointsToSearch.isEmpty()) {
            ArrayList<Point> currentIterationSearch = new ArrayList<>(pointsToSearch);
            pointsToSearch = new ArrayDeque<>();
            for (Point point : currentIterationSearch) {
                if (grid[point.row()][point.col()] == 'S') {
                    return instructions;
                }
                if (canMoveTo(point.down(), grid, visited)) {
                    pointsToSearch.add(point.down());
                    visited.add(point.down());
                }
                if (canMoveTo(point.up(), grid, visited)) {
                    pointsToSearch.add(point.up());
                    visited.add(point.up());
                }
                if (canMoveTo(point.right(), grid, visited)) {
                    pointsToSearch.add(point.right());
                    visited.add(point.right());
                }
                if (canMoveTo(point.left(), grid, visited)) {
                    pointsToSearch.add(point.left());
                    visited.add(point.left());
                }
            }
            instructions++;
        }
        return -1;
    }

    private boolean canMoveTo(Point point, char[][] grid, Set<Point> visited) {
        return point.isValid(grid) && !visited.contains(point) && Set.of('.', 'S').contains(point.resolve(grid));
    }

    private record Point(int row, int col) {

        public Point down() {
            return new Point(row + 1, col);
        }

        public Point up() {
            return new Point(row - 1, col);
        }

        public Point left() {
            return new Point(row, col - 1);
        }

        public Point right() {
            return new Point(row, col + 1);
        }

        public boolean isValid(char[][] grid) {
            return row >= 0 && row < grid.length && col >= 0 && col < grid[0].length;
        }

        public char resolve(char[][] grid) {
            return grid[row][col];
        }
    }
}
