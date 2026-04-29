class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        // Try starting DFS from every cell
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfs(board, word, r, c, 0, new boolean[rows][cols])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int row, int col, int index, boolean[][] visited) {
        // 1️⃣ Bounds check
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }

        // 2️⃣ Already visited
        if (visited[row][col]) {
            return false;
        }

        // 3️⃣ Character mismatch
        if (board[row][col] != word.charAt(index)) {
            return false;
        }

        // 4️⃣ Last character matched → success
        if (index == word.length() - 1) {
            return true;
        }

        // 5️⃣ Mark as visited
        visited[row][col] = true;

        // 6️⃣ Explore 4 directions
        boolean found = dfs(board, word, row + 1, col, index + 1, visited) ||
                        dfs(board, word, row - 1, col, index + 1, visited) ||
                        dfs(board, word, row, col + 1, index + 1, visited) ||
                        dfs(board, word, row, col - 1, index + 1, visited);

        // 7️⃣ Backtrack
        visited[row][col] = false;

        return found;
    }

    
}
