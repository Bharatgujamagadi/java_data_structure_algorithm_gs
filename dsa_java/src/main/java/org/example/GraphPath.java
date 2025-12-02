package org.example;

import java.util.*;

public class GraphPath {

    public static boolean pathExists(int n, int[][] edges, int src, int dest) {
        if (n == 0) return false;
        if (src == dest) return true;


        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < n; i++) graph.put(i, new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
        }

        boolean[] visited = new boolean[n];
        return dfs(graph, src, dest, visited);
    }

    private static boolean dfs(Map<Integer, List<Integer>> graph, int node, int dest, boolean[] visited) {
        if (node == dest) return true;
        if (visited[node]) return false;

        visited[node] = true;
        for (int neighbor : graph.get(node)) {
            if (dfs(graph, neighbor, dest, visited)) return true;
        }
        return false;
    }
}

