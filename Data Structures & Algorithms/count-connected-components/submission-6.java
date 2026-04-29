class Solution {
    boolean[] visited;
    int clusters;

    public int countComponents(int n, int[][] edges) {
        /**
            -Create adjaceny list map of graph 
            -Create map of node:cluster
            -Loop through each node from 1..n
            -For each node, go to connected nodes and update cluster (if not -1). Increment global counter of clusters

        */


        // Construct graph
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for(int edgeIndex = 0; edgeIndex < edges.length; edgeIndex++){
            int[] edge = edges[edgeIndex];
            int fromNode = edge[0];
            int toNode = edge[1];

            graph.computeIfAbsent(fromNode, k -> new LinkedList<>()).add(toNode);
            graph.computeIfAbsent(toNode, k -> new LinkedList<>()).add(fromNode);
        }

        System.out.println("Graph " + graph);

        
        // Loop through all nodes
        visited = new boolean[n];
        clusters = 0;
        for(int startNode = 0; startNode < n; startNode++){
            if(!visited[startNode]){
                dfs(startNode, graph);
                clusters++;
            }
        }

        System.out.println("Clusters" + clusters);
        return clusters;
    }

    public void dfs(int node, Map<Integer, List<Integer>> graph){
        visited[node] = true; // mark node as visited

        if(!graph.containsKey(node)){
            return;
        }
        
        List<Integer> neighbours = graph.get(node);

        

        for(Integer neighbour : neighbours){
            if(!visited[neighbour]){
                dfs(neighbour, graph);
            }
        }


    }
}
