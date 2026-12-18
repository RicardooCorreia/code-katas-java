package code.wars.rgb_to_hex_conversion;

public class RgbToHex {

    private static final int BASE = 16;
    private static final int MAX_RGB_VALUE = 255;
    private static final int MIN_RGB_VALUE = 0;

    public static String rgb(int red, int green, int blue) {

        return toHex(red) + toHex(green) + toHex(blue);
    }

    private static String toHex(int colorValue) {

        int clamped = Math.clamp(colorValue, MIN_RGB_VALUE, MAX_RGB_VALUE);

        int division = clamped / BASE;
        int remainder = clamped % BASE;

        char first = numberToBase16(division);
        char second = numberToBase16(remainder);

        return "" + first + second;
    }

    private static char numberToBase16(int number) {

        if (number < 10) {
            return (char) (number + '0');
        } else {
            return (char) (number - 10 + 'A');
        }
    }
}
