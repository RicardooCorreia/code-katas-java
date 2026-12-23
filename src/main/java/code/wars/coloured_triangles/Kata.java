package code.wars.coloured_triangles;

public class Kata {

    public static char triangle(final String row) {

        return resolve(row.toCharArray());
    }

    private static char resolve(char[] colorRow) {

        if (colorRow.length == 0) return 0;
        if (colorRow.length == 1) return colorRow[0];

        char[] newRow = new char[colorRow.length - 1];
        for (int i = 0; i < colorRow.length - 1; i++) {
            newRow[i] = mix(colorRow[i], colorRow[i + 1]);
        }

        return resolve(newRow);
    }

    private static char mix(char color1, char color2) {

        if (color1 == color2) {
            return color1;
        } else if (anyIs('B', color1, color2) && anyIs('G', color1, color2)) {
            return 'R';
        } else if (anyIs('R', color1, color2) && anyIs('G', color1, color2)) {
            return 'B';
        } else {
            return 'G';
        }
    }

    private static boolean anyIs(char color, char... colors) {

        for (char c : colors) {
            if (c == color) return true;
        }
        return false;
    }
}