package org.example;

import java.util.*;

public class ConnectedComponents {

    public static int countComponents(int n, int[][] edges) {
        if (n <= 0) return 0;

        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();

        if (edges != null) {
            for (int[] e : edges) {
                if (e == null || e.length < 2) continue;
                int u = e[0], v = e[1];
                if (u >= 0 && u < n && v >= 0 && v < n) {
                    adj[u].add(v);
                    adj[v].add(u);
                }
            }
        }

        boolean[] visited = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                dfsMark(i, adj, visited);
            }
        }
        return count;
    }

    private static void dfsMark(int node, List<Integer>[] adj, boolean[] visited) {
        visited[node] = true;
        for (int nei : adj[node]) {
            if (!visited[nei]) dfsMark(nei, adj, visited);
        }
    }
}
