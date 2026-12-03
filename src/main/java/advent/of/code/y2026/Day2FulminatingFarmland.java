package advent.of.code.y2026;

import java.util.List;
import java.util.Map;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Day2FulminatingFarmland {

    private static final List<Character> WAYPOINTS = List.of('r', 'o', 'y', 'g', 'b', 'v');

    public long distance(String program) {

        int currentWaypointIndex = 0;
        long travelledDistance = 0;

        for (char nextWaypoint : program.toCharArray()) {
            int nextWaypointIndex = WAYPOINTS.indexOf(nextWaypoint);
            travelledDistance += distanceBetween(currentWaypointIndex, nextWaypointIndex);
            currentWaypointIndex = nextWaypointIndex;
        }
        return travelledDistance;
    }

    public long maxDistance(String program) {

        Map<Character, Long> waypointCount = program.chars()
                .mapToObj(c -> (char) c)
                .collect(groupingBy(identity(), counting()));

        int currentWaypointIndex = 0;
        long maxDistance = 0;

        int size = WAYPOINTS.size();
        for (int i = 0; i < size; i++) {
            int index = (size - i) % size;
            if (waypointCount.containsKey(WAYPOINTS.get(index))) {
                long count = waypointCount.get(WAYPOINTS.get(index));
                if (index == currentWaypointIndex) { // full loop
                    maxDistance = maxDistance + (count * size);
                } else {
                    int firstDistance = distanceBetween(currentWaypointIndex, index);
                    maxDistance += firstDistance;
                    maxDistance = maxDistance + ((count - 1) * size);
                }
                currentWaypointIndex = index;
            }
        }

        return maxDistance;
    }

    private static int distanceBetween(int from, int to) {
        return (to - from + WAYPOINTS.size() - 1) % WAYPOINTS.size() + 1;
    }
}
