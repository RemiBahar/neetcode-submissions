/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    List<List<Integer>> values = new ArrayList<>();

    public List<List<Integer>> levelOrder(TreeNode root) {
        values = new ArrayList<>();
        levelOrder(root, 1);
        return values;
    }

    public void levelOrder(TreeNode node, int depth){
        // Base case - null node
        if(node == null){
            return;
        }

        // Add new level if level doesnt exist yet
        if(values.size() < depth){
            LinkedList<Integer> newLevel = new LinkedList<>();
            newLevel.add(node.val);
            values.add(newLevel);
        }
        // Add to existing level if level exists
        else {
            values.get(depth - 1).add(node.val);
        }

        // Recursive step: traverse left, right
        levelOrder(node.left, depth + 1);
        levelOrder(node.right, depth + 1);

        return;
    }
}
