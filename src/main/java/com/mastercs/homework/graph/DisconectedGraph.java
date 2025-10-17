package com.mastercs.homework.graph;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DisconectedGraph {

    private int numberOfNodes;

    private List<List<Integer>> edges = new ArrayList<>();

    public DisconectedGraph() {

    }

    public void findSubGraphDfs() {

        readSourceFile();

        Map<Integer, List<Integer>> adjacencyMap = new HashMap<>();

        // 0-NotVisited 1-Visited
        byte[] visited = new byte[numberOfNodes];

        List<List<Integer>> subGraphs = new ArrayList<>();

        for (int i = 0; i < numberOfNodes; i++) {
            adjacencyMap.putIfAbsent(i, new ArrayList<>());
        }

        for (int i = 0; i < edges.size(); i++) {
            int origin = edges.get(i).get(0);
            int destination = edges.get(i).get(1);
            adjacencyMap.get(origin).add(destination);
            adjacencyMap.get(destination).add(origin);
        }

        for (int currentNode = 0; currentNode < numberOfNodes; currentNode++) {
            if (visited[currentNode] == 0) {
                List<Integer> auxSubGraph = new ArrayList<>();
                dfs(currentNode, visited, adjacencyMap, auxSubGraph);
                if (!auxSubGraph.isEmpty())
                    subGraphs.add(auxSubGraph);
            }
        }

        System.out.println("Disconnected subgraphs:");
        subGraphs.forEach(list -> {
            list.forEach(node -> System.out.print(node + " "));
            System.out.println();
        });
    }

    private void dfs(int currentNode, byte[] visited, Map<Integer, List<Integer>> graph, List<Integer> subGraph) {
        if (visited[currentNode] == 1) {
            return;
        }

        visited[currentNode] = 1;
        subGraph.add(currentNode);

        for (Integer edge : graph.get(currentNode)) {
            if (visited[edge] == 0) {
                dfs(edge, visited, graph, subGraph);
            }
        }
    }

    private void readSourceFile() {
        try (InputStream inputStream = DisconectedGraph.class.getResourceAsStream("/Grafo_no_conexo-2.txt")) {

            if (inputStream == null) {
                System.out.println("File not Found");
                return;
            }
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                parseData(reader);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void parseData(BufferedReader reader)
            throws IOException {

        String line;
        while ((line = reader.readLine()) != null) {

            if (lineContainsListOfNodes(line)) {

                String nodes = line.substring(line.indexOf("(") + 1, line.indexOf(")"));

                numberOfNodes = nodes.split(",").length;
            } else if (lineContainsEdges(line)) {
                String innerEdges = line.substring(line.indexOf("{") + 1, line.indexOf("}"));

                List<Integer> intEdges = Arrays.stream(innerEdges.split(","))
                        .map(String::trim)
                        .map(Integer::valueOf)
                        .toList();

                edges.add(intEdges);
            }
        }
    }

    private static boolean lineContainsListOfNodes(String line) {
        return line.contains("(") && line.contains(")");
    }

    private static boolean lineContainsEdges(String line) {
        return line.contains("{") && line.contains("}");
    }

}
