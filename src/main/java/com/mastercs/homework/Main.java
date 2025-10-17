package com.mastercs.homework;

import com.mastercs.homework.graph.DisconectedGraph;
import com.mastercs.homework.graph.WeightedGraph;

public class Main {

    static void main() {
//        testDisconectedGraph();
        testWeightedGraph();
    }

    static void testDisconectedGraph() {
        DisconectedGraph disconectedGraph = new DisconectedGraph();
        disconectedGraph.findSubGraphDfs();
    }

    static  void testWeightedGraph() {
        WeightedGraph weightedGraph = new WeightedGraph();
        weightedGraph.dijkstraAlgorithm();
    }

}
