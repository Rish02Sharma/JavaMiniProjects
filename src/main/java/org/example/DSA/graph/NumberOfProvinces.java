package org.example.DSA.graph;

public class NumberOfProvinces {

    public static void main(String[] args) {
        int[][] isConnected = {
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };

        int V = isConnected.length;
        int[] visited = new int[V];
        int province = 0;

        for(int i=0; i<V; i++) {
            if(visited[i] != 1){
                province++;
                dfs(i, isConnected, visited);
            }
        }

        System.out.println("No of provinces: " + province);

    }

    private static void dfs(int node, int[][] isConnected, int[] visited) {
        int V = isConnected.length;
        visited[node] = 1;

        for(int j=0; j<V; j++){

            if(isConnected[node][j]==1 && visited[j]!=1){
                dfs(j, isConnected, visited);
            }
        }
    }
}
