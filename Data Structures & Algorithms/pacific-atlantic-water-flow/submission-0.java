class Solution {
    enum Ocean {
        PACIFIC, ATLANTIC
    }

    record Point(int row, int col){};

    Set<Point> pacificReachable = new HashSet<>();
    Set<Point> atlanticReachable = new HashSet<>();
    Set<Point> pacificAndAtlanticReachable = new HashSet<>();
    //boolean[][] visited;
    
    
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        // Reset variables
        pacificReachable = new HashSet<>();
        atlanticReachable = new HashSet<>();
        pacificAndAtlanticReachable = new HashSet<>();
        //visited = new boolean[heights.length][heights[0].length];

        // Start from Pacific ocean border cells
        for(int colNo = 0; colNo < heights[0].length; colNo++){
            dfs(heights, 0, colNo, new boolean[heights.length][heights[0].length], Integer.MIN_VALUE, Ocean.PACIFIC);
        }

        for(int rowNo = 0; rowNo < heights.length; rowNo++){
            dfs(heights, rowNo, 0, new boolean[heights.length][heights[0].length], Integer.MIN_VALUE, Ocean.PACIFIC);
        }

        // Start from Atlantic ocean border cells
        for(int colNo = 0; colNo < heights[0].length; colNo++){
            dfs(heights, heights.length - 1, colNo, new boolean[heights.length][heights[0].length], Integer.MIN_VALUE, Ocean.ATLANTIC);
        }

        for(int rowNo = 0; rowNo < heights.length; rowNo++){
            dfs(heights, rowNo, heights[0].length - 1, new boolean[heights.length][heights[0].length], Integer.MIN_VALUE, Ocean.ATLANTIC);
        }

        // Return result
        List<List<Integer>> result = new ArrayList<>();

        for(Point point : pacificAndAtlanticReachable){
            result.add(Arrays.asList(point.row, point.col));
        }

        return result;
        
    }

    public void dfs(int[][] heights, int rowNo, int colNo, boolean[][] visited, int previousHeight, Ocean ocean){
        // Base case
        if(rowNo < 0 || colNo < 0 || rowNo >= heights.length || colNo >= heights[0].length || visited[rowNo][colNo] || heights[rowNo][colNo] < previousHeight){
            return;
        }

        // Mark reachable
        Point currentPoint = new Point(rowNo, colNo);

        if(ocean == Ocean.PACIFIC){
            pacificReachable.add(currentPoint);
        } else {
            atlanticReachable.add(currentPoint);
        }

        // Add to final set if in both oceans
        if(pacificReachable.contains(currentPoint) && atlanticReachable.contains(currentPoint)){
            pacificAndAtlanticReachable.add(currentPoint);
        }

        // Mark as visited
        visited[rowNo][colNo] = true;

        // Recursive step explore in 4 directions
        dfs(heights, rowNo + 1, colNo, visited, heights[rowNo][colNo], ocean);
        dfs(heights, rowNo - 1, colNo, visited, heights[rowNo][colNo], ocean);
        dfs(heights, rowNo, colNo + 1, visited, heights[rowNo][colNo], ocean);
        dfs(heights, rowNo, colNo - 1, visited, heights[rowNo][colNo], ocean);

        return;

    }


}
