package advent.of.code.y2026;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day7LavaFlows {
    private static final Pattern AT_PATTERN = Pattern.compile("(?<point>\\w+) is at (?<x>-?\\d+),(?<y>-?\\d+)");
    private static final Pattern FROM_PATTERN = Pattern.compile("(?<point>\\w+) is (?<x>[+-]\\d+),(?<y>[+-]\\d+) from (?<from>\\w+)");
    private static final Pattern BETWEEN_PATTERN = Pattern.compile("(?<point>\\w+) is between (?<a>\\w+) and (?<b>\\w+)");
    public static final Map<String, Point> EMPTY_MAP = Map.of();

    public Point locationOf(List<String> input, String pointToFind) {

        List<Map.Entry<String, Instruction>> parsed = input.stream()
                .map(Day7LavaFlows::parse)
                .toList();

        Map<String, List<Instruction>> instructions = Stream.concat(
                        parsed.stream(),
                        parsed.stream().flatMap(entry -> entry.getValue().inversions(entry.getKey()).entrySet().stream()))
                .collect(Collectors.groupingBy(Map.Entry::getKey, Collectors.mapping(Map.Entry::getValue, Collectors.toList())));

        Map<String, Point> points = new HashMap<>();

        instructions.forEach((key, value) -> value
                .stream()
                .filter(instruction -> !instruction.hasDependencies())
                .findFirst()
                .ifPresent(instruction -> points.put(key, instruction.resolve(EMPTY_MAP))));

        int previousResolved = 0;
        while (previousResolved != points.size()) {
            previousResolved = points.size();
            for (Map.Entry<String, List<Instruction>> entry : instructions.entrySet()) {
                if (!points.containsKey(entry.getKey())) {
                    entry.getValue()
                            .stream()
                            .filter(instruction -> containsDependencies(instruction, points))
                            .map(instruction -> instruction.resolve(points))
                            .findAny()
                            .ifPresent(point -> points.put(entry.getKey(), point));
                }
            }
        }

        return points.get(pointToFind);
    }

    private boolean containsDependencies(Instruction value, Map<String, Point> points) {

        for (String dependency : value.dependencies()) {
            if (!points.containsKey(dependency)) {
                return false;
            }
        }
        return true;
    }

    private static Map.Entry<String, Instruction> parse(String line) {

        Matcher at = AT_PATTERN.matcher(line);
        if (at.matches()) {
            return Map.entry(at.group("point"),
                    new Instruction.At(Integer.parseInt(at.group("x")), Integer.parseInt(at.group("y"))));
        }

        Matcher from = FROM_PATTERN.matcher(line);
        if (from.matches()) {
            return Map.entry(from.group("point"),
                    new Instruction.From(from.group("from"),
                            new Point(Integer.parseInt(from.group("x")), Integer.parseInt(from.group("y")))));
        }

        Matcher between = BETWEEN_PATTERN.matcher(line);
        if (between.matches()) {
            return Map.entry(between.group("point"),
                    new Instruction.Between(between.group("a"), between.group("b")));
        }

        throw new IllegalArgumentException("Unknown instruction: " + line);
    }


    private sealed interface Instruction {

        List<String> dependencies();

        default boolean hasDependencies() {
            return !dependencies().isEmpty();
        }

        Point resolve(Map<String, Point> points);

        // instructions that find each dependency from `point` (the location this instruction defines)
        Map<String, Instruction> inversions(String point);

        record At(int x, int y) implements Instruction {

            @Override
            public List<String> dependencies() {
                return List.of();
            }

            @Override
            public Point resolve(Map<String, Point> points) {
                return new Point(x, y);
            }

            @Override
            public Map<String, Instruction> inversions(String point) {
                return Map.of();
            }
        }

        record Between(String a, String b) implements Instruction {

            @Override
            public List<String> dependencies() {
                return List.of(a, b);
            }

            @Override
            public Point resolve(Map<String, Point> points) {
                Point pointA = points.get(a());
                Point pointB = points.get(b());
                return new Point((pointA.x() + pointB.x()) / 2, (pointA.y() + pointB.y()) / 2);
            }

            // point is halfway between a and b, so a = 2 * point - b and b = 2 * point - a
            @Override
            public Map<String, Instruction> inversions(String point) {
                return Map.of(
                        a(), new Mirror(point, b()),
                        b(), new Mirror(point, a()));
            }
        }

        // the location on the other side of `center` from `other`: 2 * center - other
        record Mirror(String center, String other) implements Instruction {

            @Override
            public List<String> dependencies() {
                return List.of(center, other);
            }

            @Override
            public Point resolve(Map<String, Point> points) {
                Point pointCenter = points.get(center());
                Point pointOther = points.get(other());
                return new Point(2 * pointCenter.x() - pointOther.x(), 2 * pointCenter.y() - pointOther.y());
            }

            // only parsed instructions are inverted, so an inverse never needs its own inverse
            @Override
            public Map<String, Instruction> inversions(String point) {
                return Map.of();
            }
        }

        record From(String from, Point addition) implements Instruction {

            @Override
            public List<String> dependencies() {
                return List.of(from());
            }

            @Override
            public Point resolve(Map<String, Point> points) {
                Point point = points.get(from());
                return new Point(point.x() + addition().x(), point.y() + addition().y());
            }

            @Override
            public Map<String, Instruction> inversions(String point) {
                return Map.of(from(), new From(point, new Point(-addition().x(), -addition().y())));
            }
        }
    }

    public record Point(int x, int y) {

        @Override
        public String toString() {
            return "%s,%s".formatted(x(), y());
        }
    }
}
