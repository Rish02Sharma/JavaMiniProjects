package org.example.DSA.graph;

import java.util.*;

public class BFS {

    private static ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> graph){
        int[] visited = new int[graph.size()];
        Arrays.fill(visited, 0);
        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> result = new ArrayList<>();
        int src=0;
        visited[src]=1;
        q.add(src);

        while(!q.isEmpty()){
            Integer u = q.poll();
            result.add(u);

            for(Integer l: graph.get(u)){
                if(visited[l]==0){
                    visited[l] = 1;
                    q.add(l);
                }
            }
        }

        return result;
    }

    private static void addEdge(ArrayList<ArrayList<Integer>> graph, int u, int v){
        // This is for undirected graph we are adding data at both the edges and value point
        graph.get(u).add(v);
        graph.get(v).add(u);
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        int V = 5;

        for(int i=0; i<V; i++){
            graph.add(new ArrayList<>());
        }

        addEdge(graph, 1, 2);
        addEdge(graph, 1, 0);
        addEdge(graph, 2, 0);
        addEdge(graph, 2, 3);
        addEdge(graph, 2, 4);

        ArrayList<Integer> res = bfs(graph);

        for(int r: res){
            System.out.println(r);
        }
    }



    // For discontinued graph

    static void bfsConnected(ArrayList<ArrayList<Integer>> adj, int src, boolean[] visited, ArrayList<Integer> res) {
        Queue<Integer> q = new LinkedList<>();
        visited[src] = true;
        q.add(src);

        while (!q.isEmpty()) {
            int curr = q.poll();
            res.add(curr);

            // visit all the unvisited
            // neighbours of current node
            for (int x : adj.get(curr)) {
                if (!visited[x]) {
                    visited[x] = true;
                    q.add(x);
                }
            }
        }
    }

    // BFS for all components (handles disconnected graphs)
    static ArrayList<Integer> bfsDis(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        ArrayList<Integer> res = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i])
                bfsConnected(adj, i, visited, res);
        }
        return res;
    }
}
