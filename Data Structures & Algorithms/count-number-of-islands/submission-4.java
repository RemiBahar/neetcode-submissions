class Solution {
    
    boolean[][] visited;
    int islandCount = 0;

    public int numIslands(char[][] grid) {
        // Initalize
        islandCount = 0;
        int rowCount = grid.length;
        int colCount = grid[0].length;
        visited = new boolean[rowCount][colCount];

        // Scan grid and call DFS on each cell
        for(int rowNo = 0; rowNo < rowCount; rowNo++){
            for(int colNo = 0; colNo < colCount; colNo++){
                if(grid[rowNo][colNo] == '1' && !visited[rowNo][colNo]){
                    islandCount++;
                    dfs(grid, rowNo, colNo);
                }
            }
        }

        return islandCount;
    }

    public void dfs(char[][] grid, int rowNo, int colNo){
        // Base case: exit if cell is visited or is water or is out of bounds
        if (rowNo < 0 || colNo < 0 || rowNo >= grid.length || colNo >= grid[0].length) return;
        if (visited[rowNo][colNo] || grid[rowNo][colNo] == '0') return;

        

        // Mark as visited
        visited[rowNo][colNo] = true;

        // Recursive step
        dfs(grid, rowNo + 1, colNo);
        dfs(grid, rowNo - 1, colNo);
        dfs(grid, rowNo, colNo + 1);
        dfs(grid, rowNo, colNo - 1);
    }
}
