package org.example;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

public class PathExistsDFSTest {
    @Test
    void exampleCase() {
        int n = 5;
        int[][] edges = {{0,1},{0,2},{1,3},{3,4}};
        assertTrue(GraphPath.pathExists(n, edges, 0, 4));
    }

    @Test
    void emptyGraph() {
        // n = 0 (empty graph) -> no path
        assertFalse(GraphPath.pathExists(0, null, 0, 0));
    }

    @Test
    void srcEqualsDestValidNode() {
        int n = 3;
        int[][] edges = {{0,1},{1,2}};
        // same node and in-range -> true
        assertTrue(GraphPath.pathExists(n, edges, 1, 1));
    }

    @Test
    void disconnectedGraphNoPath() {
        int n = 4;
        int[][] edges = {{0,1},{2,3}}; // component {0,1} and {2,3}
        assertFalse(GraphPath.pathExists(n, edges, 0, 3));
    }

    @Test
    void cycleGraphPathExists() {
        int n = 4;
        int[][] edges = {{0,1},{1,2},{2,0},{2,3}}; // cycle between 0-1-2 and edge to 3
        assertTrue(GraphPath.pathExists(n, edges, 0, 3));
    }

}
