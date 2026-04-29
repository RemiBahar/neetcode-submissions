/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        return cloneGraph(node, new HashMap<>());
    }

    public Node cloneGraph(Node node, Map<Node, Node> visited){
        // Base call - null node or visited
        if(node == null ){
            return null;
        }

        if(visited.containsKey(node)){
            return visited.get(node);
        }

        // Process current node
        Node clonedNode = new Node(node.val);
        visited.put(node, clonedNode);

        // Recursive case - call on all neighbors
        for(Node neighbor : node.neighbors){
            clonedNode.neighbors.add(cloneGraph(neighbor, visited));
        }

        return clonedNode;
    }
}