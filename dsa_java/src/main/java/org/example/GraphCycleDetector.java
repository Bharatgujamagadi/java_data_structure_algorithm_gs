package org.example;

import java.util.*;

public class GraphCycleDetector {

    public static boolean hasCycle(int n, int[][] edges) {
        if (n <= 0) return false;

        // Build adjacency list
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        if (edges != null) {
            for (int[] e : edges) {
                if (e == null || e.length < 2) continue;
                int u = e[0], v = e[1];
                if (u >= 0 && u < n && v >= 0 && v < n) {
                    adj[u].add(v);
                }
            }
        }

        int[] color = new int[n]; // 0 = unvisited, 1 = visiting, 2 = visited

        for (int i = 0; i < n; i++) {
            if (color[i] == 0) {
                if (dfsDetect(i, adj, color)) return true;
            }
        }
        return false;
    }

    private static boolean dfsDetect(int node, List<Integer>[] adj, int[] color) {
        color[node] = 1; // mark visiting
        for (int nei : adj[node]) {
            if (color[nei] == 1) {
                // back-edge to node on current recursion stack -> cycle
                return true;
            } else if (color[nei] == 0) {
                if (dfsDetect(nei, adj, color)) return true;
            }
        }
        color[node] = 2; // done
        return false;
    }
}
