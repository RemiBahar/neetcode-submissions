class Solution {
    // Global state (change later)
    boolean valid;
    boolean[] visited;
    int visitedCount;

    /**
    Valid tree:
    -Number of nodes is n - 1 (since each node has one parent)
    -Cannot have cycles
    */
    public boolean validTree(int n, int[][] edges) {
        // Exit if impossible to be valid (more edges than nodes)
        if(edges.length != n - 1){
            return false;
        }

        // Exit if n=1 and no edges
        if(edges.length == 0){
            return true;
        }
        
        // Construct graph from adjacency list
        Map<Integer, List<Integer>> graph = new HashMap<>();

        for(int edgeIndex = 0; edgeIndex < edges.length; edgeIndex++){
            Integer from = edges[edgeIndex][0];
            Integer to = edges[edgeIndex][1];

            if(!graph.containsKey(from)){
                List<Integer> neighbours = new LinkedList<>();
                neighbours.add(to);
                graph.put(from, neighbours);
            } else {
                graph.get(from).add(to); // no duplicate edges so no need of set
            }

            if(!graph.containsKey(to)){
                List<Integer> neighbours = new LinkedList<>();
                neighbours.add(from);
                graph.put(to, neighbours);
            } else {
                graph.get(to).add(from); // no duplicate edges so no need of set
            }

        }

        System.out.println(graph);

        // DFS 
        visitedCount = 0;
        valid = true;
        visited = new boolean[n];
        dfs(edges[0][0], graph, -1);
        System.out.println(visitedCount);

        return valid && visitedCount == n;
    }

    public void dfs(int node, Map<Integer, List<Integer>> graph, int parent){
        // Base case - cycle
        if(visited[node]){
            valid = false;
            return;
        } 
        
        // Base case - no neighbors
        if(!graph.containsKey(node)){
            valid = false;
            return;
        }

        visitedCount++;

        List<Integer> neighbors = graph.get(node);

        // Mark current node as visited
        visited[node] = true;

        // Call DFS on neighbors
        for(int neighbor : neighbors){
            if(neighbor != parent){
                dfs(neighbor, graph, node);
            }
        }

        return;
    }
}
