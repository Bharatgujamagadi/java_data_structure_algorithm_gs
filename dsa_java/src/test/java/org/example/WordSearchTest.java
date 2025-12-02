package org.example;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class WordSearchTest {
    @Test


    void exampleABCCED() {
        char[][] board = {
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'}
        };
        assertThat(WordSearch.exist(board, "ABCCED")).isTrue();
    }

    @Test
    void exampleSEE() {
        char[][] board = {
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'}
        };
        assertThat(WordSearch.exist(board, "SEE")).isTrue();
    }

    @Test
    void exampleABCBFalse() {
        char[][] board = {
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'}
        };
        assertThat(WordSearch.exist(board, "ABCB")).isFalse();
    }

    @Test
    void emptyBoard() {
        char[][] empty = new char[0][0];
        assertThat(WordSearch.exist(empty, "A")).isFalse();
        assertThat(WordSearch.exist(null, "")).isTrue(); // empty word -> true
    }

    @Test
    void wordLongerThanCells() {
        char[][] board = {
                {'A','B'},
                {'C','D'}
        };
        // 4 cells but word length 5
        assertThat(WordSearch.exist(board, "ABCDE")).isFalse();
    }

    @Test
    void repeatedLettersVisitedTracking() {
        char[][] board = {
                {'A','A','A'},
                {'A','A','A'},
                {'A','A','A'}
        };
        // word length 9 should be possible using each cell once
        assertThat(WordSearch.exist(board, "AAAAAAAAA")).isTrue();
        // word length 10 impossible
        assertThat(WordSearch.exist(board, "AAAAAAAAAA")).isFalse();
        // ensure path uses distinct cells (not reusing a single cell)
        assertThat(WordSearch.exist(board, "AAAA")).isTrue();
    }

    @Test
    void singleCellMatchesAndNotMatches() {
        char[][] board = {{'Z'}};
        assertThat(WordSearch.exist(board, "Z")).isTrue();
        assertThat(WordSearch.exist(board, "A")).isFalse();
        assertThat(WordSearch.exist(board, "")).isTrue(); // empty word
    }

}
