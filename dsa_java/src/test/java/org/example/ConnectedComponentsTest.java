package org.example;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


public class ConnectedComponentsTest {
    @Test
    void exampleCase() {
        int n = 5;
        int[][] edges = {{0,1},{1,2},{3,4}};
        assertThat(ConnectedComponents.countComponents(n, edges)).isEqualTo(2);
    }


    @Test
    void noEdgesEachNodeIsComponent() {
        int n = 4;
        int[][] edges = {}; // empty
        assertThat(ConnectedComponents.countComponents(n, edges)).isEqualTo(4);
    }

    @Test
    void fullyConnectedGraphSingleComponent() {
        int n = 4;
        // make a clique
        int[][] edges = {
                {0,1},{0,2},{0,3},
                {1,2},{1,3},
                {2,3}
        };
        assertThat(ConnectedComponents.countComponents(n, edges)).isEqualTo(1);
    }

}
