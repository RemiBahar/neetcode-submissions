class Solution {
    /**

    Odd m even n - 10
    [1 1 1 1]
    [1 1 1 1]
    [1 1 1 1]

    [1 1 1]
    [1 1 1]
    [1 1 1]

    [1 1]
    []

    Even m odd n - 3
    [1 1 1]
    [1 1 1]
    
    [1 1]
    [1 1]
    2

    [1 1]
    1

    [4]

    Odd m odd n - 6
    [1 1 1]
    [1 1 1]
    [1 1 1]

    Even m even n - 20
    [1 1 1 1]
    [1 1 1 1]
    [1 1 1 1]
    [1 1 1 1]



    */
    public int uniquePaths(int m, int n) {
        return dfs(0, 0, m, n);
    }

    public int dfs(int rowNo, int colNo, int m, int n){
        // Out of bounds
        if(rowNo > m || colNo > n){
            return 0;
        }

        // Bottom-right
        if(rowNo == m - 1 && colNo == n - 1){
            return 1;
        }

        return dfs(rowNo + 1, colNo, m, n) + dfs(rowNo, colNo + 1, m, n);
    }


}
