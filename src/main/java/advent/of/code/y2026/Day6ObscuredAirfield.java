package advent.of.code.y2026;

import java.util.*;

public class Day6ObscuredAirfield {

    public String centerPoint(List<String> input) {

        Map<String, Set<String>> graph = createGraph(input);
        for (Map.Entry<String, Set<String>> edge : graph.entrySet()) {
            if (edge.getValue().size() == 4) { // candidate
                Set<String> seen = new HashSet<>();
                seen.add(edge.getKey());
                Deque<String> queue = new ArrayDeque<>(edge.getValue());
                int finished = 0;
                while (finished == 0) {
                    int ringSize = queue.size();
                    for (int i = 0; i < ringSize; i++) {
                        Set<String> strings = graph.get(queue.poll());
                        if (strings.size() < 4) {
                            finished++;
                        } else {
                            for (String light : strings) {
                                if (seen.add(light)) {
                                    queue.add(light);
                                }
                            }
                        }
                    }
                }
                if (finished == 4) {
                    return edge.getKey();
                }
            }
        }
        return "";
    }

    public String coordinatesOf(List<String> input,
                                Map<String, String> anchors,
                                String light) {

        Map<String, Set<String>> graph = createGraph(input);
        Map.Entry<String, Set<String>> corner = graph.entrySet()
                .stream()
                .filter(stringSetEntry -> stringSetEntry.getValue().size() == 2)
                .findFirst()
                .orElseThrow();

        // TODO :: finish it

        return "";
    }

    private static Map<String, Set<String>> createGraph(List<String> input) {
        Map<String, Set<String>> graph = new HashMap<>();

        for (String line : input) {
            String[] parts = line.split("-");
            String id = parts[0];

            String[] connected = parts[1].split(",");
            graph.putIfAbsent(id, new HashSet<>());
            Set<String> connectedLights = graph.get(id);
            for (String light : connected) {
                graph.putIfAbsent(light, new HashSet<>());
                graph.get(light).add(id);
                connectedLights.add(light);
            }
        }
        return graph;
    }
}
