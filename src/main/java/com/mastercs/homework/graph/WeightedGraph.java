package com.mastercs.homework.graph;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

record Edge(int to, int weight) {
}

record NodeDistance(int node, int distance) {
}

public class WeightedGraph {
    private final Pattern NODES_PATTERN = Pattern.compile("Nodes:\\s*(\\d+(?:\\s*,\\s*\\d+)*)");

    private static final Pattern EDGE_PATTERN = Pattern
            .compile("\\((\\d+),\\s*(\\d+),\\s*\\{'weight':\\s*(\\d+)\\}\\)");

    private int numberOfNodes;

    private Map<Integer, List<Edge>> adjacencyList = new HashMap<>();

    public WeightedGraph() {

    }

    public void dijkstraAlgorithm() {
        populateAdjacencyList();
        int target = 14;
        List<Integer> solution = new ArrayList<>();
        Queue<NodeDistance> queue = new PriorityQueue<>(Comparator.comparingInt(NodeDistance::distance));
        Map<Integer, Integer> path = new HashMap<>();
        int[] distance = new int[numberOfNodes];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[0] = 0;
        queue.offer(new NodeDistance(0, 0));

        while (!queue.isEmpty()) {
            NodeDistance currentNode = queue.poll();

            if (currentNode.node() == target) {
                int node = target;
                solution.add(node);
                while (path.containsKey(node)) {
                    node = path.get(node);
                    solution.add(node);
                }
                Collections.reverse(solution);
                System.out.println(solution);
                break;
            }

            if (currentNode.distance() > distance[currentNode.node()]) {
                continue;
            }

            if (!adjacencyList.containsKey(currentNode.node())) {
                continue;
            }

            for (Edge neighbor : adjacencyList.get(currentNode.node())) {
                int tentativeDistance = distance[currentNode.node()] + neighbor.weight();
                int currentDistance = distance[neighbor.to()];

                if (tentativeDistance < currentDistance) {
                    distance[neighbor.to()] = tentativeDistance;
                    path.put(neighbor.to(), currentNode.node());
                    queue.offer(new NodeDistance(neighbor.to(), tentativeDistance));
                }
            }
        }
    }

    private void populateAdjacencyList() {
        List<String> lines = readSourceFile();
        parseData(lines);
    }

    private List<String> readSourceFile() {
        try (InputStream inputStream = WeightedGraph.class.getResourceAsStream("/Grafo_ponderado-1.txt")) {
            if (inputStream == null) {
                throw new IllegalStateException("File not found: /Grafo_ponderado-1.txt");
            }
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                return reader.lines()
                        .map(String::trim)
                        .filter(line -> !line.isBlank())
                        .toList();
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Error reading graph resource file", e);
        }
    }

    private void parseData(List<String> lines) {
        for (String line : lines) {
            Matcher nodeMatcher = NODES_PATTERN.matcher(line);
            if (nodeMatcher.matches()) {
                String nodesGroup = nodeMatcher.group(1);
                numberOfNodes = (int) Arrays.stream(nodesGroup.split(",")).count();
            }
            Matcher matcher = EDGE_PATTERN.matcher(line);
            while (matcher.find()) {
                int from = Integer.parseInt(matcher.group(1));
                int to = Integer.parseInt(matcher.group(2));
                int weight = Integer.parseInt(matcher.group(3));
                adjacencyList.computeIfAbsent(from, k -> new ArrayList<>()).add(new Edge(to, weight));

            }
        }
    }
}
