package org.example;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class GraphCycleDetectorTest {
    @Test
    void exampleHasCycle() {
        int n = 3;
        int[][] edges = {{0,1},{1,2},{2,0}};
        assertThat(GraphCycleDetector.hasCycle(n, edges)).isTrue();
    }

    @Test
    void emptyGraphNoCycle() {
        assertThat(GraphCycleDetector.hasCycle(0, null)).isFalse();
    }

    @Test
    void selfLoopIsCycle() {
        int n = 2;
        int[][] edges = {{0,0}}; // self-loop at 0
        assertThat(GraphCycleDetector.hasCycle(n, edges)).isTrue();
    }

    @Test
    void disconnectedComponentsNoCycle() {
        int n = 5;
        int[][] edges = {{0, 1}, {2, 3}}; // components {0,1}, {2,3}, {4}
        assertThat(GraphCycleDetector.hasCycle(n, edges)).isFalse();
    }

}
