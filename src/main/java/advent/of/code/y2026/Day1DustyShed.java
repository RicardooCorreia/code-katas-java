package advent.of.code.y2026;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Day1DustyShed {

    public long threeMostCommonIdsMultiplied(List<Long> ids) {
        return topElements(ids, Comparator.reverseOrder(), 3);
    }

    public long threeLeastCommonIdsMultiplied(List<Long> ids) {
        return topElements(ids, Comparator.naturalOrder(), 3);
    }

    public long topElements(List<Long> ids, Comparator<Long> comparator, int maxSize) {

        return ids.stream()
                .collect(groupingBy(identity(), counting()))
                .entrySet()
                .stream()
                .sorted((o1, o2) -> comparator.compare(o1.getValue(), o2.getValue()))
                .limit(maxSize)
                .map(Map.Entry::getKey)
                .reduce(1L, (aLong, aLong2) -> aLong * aLong2);
    }


}
