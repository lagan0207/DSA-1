
class Solution {

    public boolean exist(char[][] board, String word) {

        int m = board.length;
        int n = board[0].length;

        // Try starting from every cell
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean dfs(char[][] board, String word,
                       int row, int col, int index) {

        // All characters of word are matched
        if (index == word.length()) {
            return true;
        }

        // Check boundaries and character matching
        if (row < 0 || col < 0 ||
            row >= board.length || col >= board[0].length ||
            board[row][col] != word.charAt(index)) {

            return false;
        }

        // Store current character
        char temp = board[row][col];

        // Mark cell as visited
        board[row][col] = '#';

        // Check all four directions
        boolean found =
            dfs(board, word, row + 1, col, index + 1) ||
            dfs(board, word, row - 1, col, index + 1) ||
            dfs(board, word, row, col + 1, index + 1) ||
            dfs(board, word, row, col - 1, index + 1);

        // Restore original character
        board[row][col] = temp;

        return found;
    }
}
