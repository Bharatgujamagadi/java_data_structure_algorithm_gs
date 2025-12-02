package org.example;

public class WordSearch {
    public static boolean exist(char[][] board, String word) {
        if (word == null || word.length() == 0) return true;
        if (board == null || board.length == 0 || board[0].length == 0) return false;

        int m = board.length, n = board[0].length;
        if (word.length() > m * n) return false; // quick prune

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == word.charAt(0)) {
                    if (dfs(board, r, c, word, 0)) return true;
                }
            }
        }
        return false;
    }


    private static boolean dfs(char[][] board, int r, int c, String word, int idx) {
        if (idx == word.length()) return true; // matched all characters
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) return false;
        if (board[r][c] != word.charAt(idx)) return false;

        char saved = board[r][c];
        board[r][c] = '#';

        boolean found = dfs(board, r + 1, c, word, idx + 1)
                || dfs(board, r - 1, c, word, idx + 1)
                || dfs(board, r, c + 1, word, idx + 1)
                || dfs(board, r, c - 1, word, idx + 1);

        board[r][c] = saved;
        return found;
    }
}
