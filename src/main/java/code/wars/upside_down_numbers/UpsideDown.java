package code.wars.upside_down_numbers;

import java.util.Map;
import java.util.stream.IntStream;

public class UpsideDown {

    private static final Map<Character, Character> MAPPING = Map.of(
            '0', '0',
            '1', '1',
            '6', '9',
            '8', '8',
            '9', '6'
    );

    public int solve(int x, int y) {

        return Math.toIntExact(IntStream.range(x, y)
                .filter(this::isTheSameUpsideDown)
                .count());
    }

    private boolean isTheSameUpsideDown(int number) {

        StringBuilder stringBuilder = new StringBuilder(String.valueOf(number)).reverse();
        for (int i = 0; i < stringBuilder.length(); i++) {
            char charAt = stringBuilder.charAt(i);
            Character upsideDownValue = MAPPING.get(charAt);

            if (upsideDownValue == null) {
                return false;
            }

            stringBuilder.setCharAt(i, upsideDownValue);
        }

        return number == Integer.parseInt(stringBuilder.toString());
    }
}