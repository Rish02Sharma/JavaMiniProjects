package org.example.DSA.graph;

import java.util.ArrayList;

public class ADJList {

    static ArrayList<ArrayList<Integer>> createUnDirectedGraph(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        // Add each edge to the adjacency list
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);

            // since the graph is undirected
            adj.get(v).add(u);
        }
        return adj;
    }

    static ArrayList<ArrayList<Integer>> createDirectedGraph(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        // Add each edge to the adjacency list
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);

        }
        return adj;
    }

    public static void main(String[] args) {
        int V = 3;

        // List of edges (u, v)
        int[][] edgesUnDirected = { {0, 1}, {0, 2}, {1, 2} };

        // Build the graph using edges
        ArrayList<ArrayList<Integer>> adjUd = createUnDirectedGraph(V, edgesUnDirected);

        int[][] edgesDirected = { {1, 0}, {1, 2}, {2, 0} };

        // Build the graph using edges
        ArrayList<ArrayList<Integer>> adjD = createDirectedGraph(V, edgesDirected);
    }
}
