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
    public int maxDepth(TreeNode root) {
        return maxDepth(root, 1, 1);
    }

    public int maxDepth(TreeNode node, int depth, int maxDepthCurrent){
        // Base case: null node so return current depth -1
        if(node == null){
            return depth - 1;
        }
        // Base case: no children so return current depth
        else if(node.left == null && node.right == null){
            return depth;
        }

        // Recursive step: explore both children
        int leftDepth = maxDepth(node.left, depth + 1, maxDepthCurrent);
        int rightDepth = maxDepth(node.right, depth + 1, maxDepthCurrent);

        // Update current max depth and return
        int maxDepth = Math.max(leftDepth, rightDepth);
        maxDepthCurrent = Math.max(maxDepth, maxDepthCurrent);

        return maxDepthCurrent;
    }
}
