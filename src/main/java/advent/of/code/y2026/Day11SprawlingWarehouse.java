package advent.of.code.y2026;

import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day11SprawlingWarehouse {

    private static final Pattern REGEX_PATTERN = Pattern.compile("acc = (?<first>[a-zA-Z0-9-]+) (?<operator>[+\\-]) (?<second>[a-zA-Z0-9-]+)(?<conditional> if acc (?<conditionalOperator>[<>]) (?<conditionalValue>[0-9-]+))?");

    public long locationOf(List<String> program, long itemNumber) {

        long accumulator = itemNumber;
        for (String instruction : program) {

            Matcher matcher = REGEX_PATTERN.matcher(instruction);
            if (matcher.matches()) {
                String first = matcher.group("first");
                String operator = matcher.group("operator");
                String second = matcher.group("second");
                String conditionalOperator = matcher.group("conditionalOperator");
                String conditionalValue = matcher.group("conditionalValue");

                accumulator = resolve(accumulator, first, operator, second, conditionalOperator, conditionalValue);
            }
        }

        return accumulator;
    }

    private long resolve(long accumulator,
                         String first,
                         String operator,
                         String second,
                         String conditionalOperator,
                         String conditionalValue) {

        if (conditionalOperator != null) {
            long valueToCompare = Long.parseLong(conditionalValue);
            if (conditionalOperator.equals(">") && accumulator <= valueToCompare || conditionalOperator.equals("<") && accumulator >= valueToCompare) {
                return accumulator;
            }
        }

        long firstNumber = Objects.equals(first, "acc") ? accumulator : Long.parseLong(first);
        long secondNumber = Objects.equals(second, "acc") ? accumulator : Long.parseLong(second);

        if (operator.equals("+"))
            return firstNumber + secondNumber;
        else
            return firstNumber - secondNumber;
    }
}
