package advent.of.code.y2026;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Day5RhythmicFactory {

    public long fancyMicrowave(String input) {

        List<Button> buttons = Arrays.stream(input.trim().split("\\s+"))
                .map(Button::get)
                .toList();

        Set<Long> seen = new HashSet<>();
        Set<Long> frontier = Set.of(0L);

        for (int press = 0; press < 3; press++) {
            frontier = frontier.stream()
                    .flatMap(value -> buttons.stream().map(button -> button.press(value)))
                    .collect(Collectors.toSet());
            seen.addAll(frontier);
        }

        return seen.stream().mapToLong(value -> value).sum();
    }

    public long fancyMicrowavePart2(String input) {

        List<Button> buttons = Arrays.stream(input.trim().split("\\s+"))
                .map(Button::get)
                .toList();

        Set<Long> seen = new HashSet<>();
        Set<Long> frontier = Set.of(0L);

        do {
            frontier = frontier.stream()
                    .flatMap(value -> buttons.stream().map(button -> button.cappedPressed(value)))
                    .collect(Collectors.toSet());
        } while (seen.addAll(frontier));

        return seen.stream().mapToLong(value -> value).sum();
    }

    private sealed interface Button {

        long press(long input);

        default long cappedPressed(long input) {
            long result = this.press(input);
            return result > 9999 ? input : result;
        }

        static String stripBrackets(String input) {
            return input.replaceAll("[\\[\\]]", "");
        }

        static Button get(String button) {
            if (button.contains("/")) {
                return new DividingButton(stripBrackets(button));
            } else if (button.contains("*")) {
                return new MultiplyingButton(stripBrackets(button));
            } else if (button.contains("->")) {
                return new ReplaceButton(stripBrackets(button));
            } else if (button.equals("[oct]")) {
                return new OctalButton();
            } else if (button.equals("[bksp]")) {
                return new DeleteButton();
            } else if (button.matches("\\[\\d+]")) {
                return new AppendingButton(stripBrackets(button));
            } else {
                throw new RuntimeException("No strategy found");
            }
        }
    }

    private record AppendingButton(String value) implements Button {

        @Override
        public long press(long input) {
            return Long.parseLong(input + value());
        }
    }

    private record MultiplyingButton(long value) implements Button {

        private MultiplyingButton(String value) {
            this(Long.parseLong(value.replaceAll("\\*", "")));
        }

        @Override
        public long press(long input) {
            return input * value();
        }
    }

    private record DividingButton(long value) implements Button {

        private DividingButton(String value) {
            this(Long.parseLong(value.replaceAll("\\/", "")));
        }

        @Override
        public long press(long input) {
            return input / value();
        }
    }

    private record ReplaceButton(String before, String after) implements Button {

        private ReplaceButton(String value) {
            String[] parts = value.split("->");
            this(parts[0], parts[1]);
        }

        @Override
        public long press(long input) {
            return Long.parseLong(String.valueOf(input).replace(before(), after()));
        }
    }

    private record DeleteButton() implements Button {

        @Override
        public long press(long input) {
            return input / 10;
        }
    }

    private record OctalButton() implements Button {

        @Override
        public long press(long input) {
            return Long.parseLong(Long.toOctalString(input));
        }
    }
}
