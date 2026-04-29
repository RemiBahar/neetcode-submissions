class Solution {
    int CLUSTER_COUNT = 0;
    boolean[] visited;
    Map<Integer, Integer> clusterMap;
    Set<Integer> clusters;

    public int countComponents(int n, int[][] edges) {
        /**
            -Create adjaceny list map of graph 
            -Create map of node:cluster
            -Loop through each node from 1..n
            -For each node, go to connected nodes and update cluster (if not -1). Increment global counter of clusters

        */

        // Initialize variables
        CLUSTER_COUNT = 0;
        clusters = new HashSet<>();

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

        // Construct cluster map
        clusterMap = new HashMap<>();
        for(int i = 0; i < n; i++){
            clusterMap.put(i, -1);
        }

        System.out.println("Cluster map: " + clusterMap);

        // Loop through all nodes
        visited = new boolean[n];
        clusters = new HashSet<>();
        for(int startNode = 0; startNode < n; startNode++){
            dfs(startNode, graph, startNode);
        }

        System.out.println("Clusters" + clusters);
        System.out.println("Cluster map" + clusterMap);
        return clusters.size();
    }

    public void dfs(int node, Map<Integer, List<Integer>> graph, int cluster){
        // Base case - visited node
        if(clusterMap.get(node) != -1 || visited[node]){
            return;
        }

        // Base case no connected components
        if(!graph.containsKey(node)){
            clusterMap.put(node, cluster);
            clusters.add(cluster);
            return;
        }

        // Recursive
        List<Integer> neighbours = graph.get(node);
        visited[node] = true; // mark node as visited
        clusterMap.put(node, cluster);
        clusters.add(cluster);

        for(Integer neighbour : neighbours){
            dfs(neighbour, graph, cluster);
        }


    }
}
