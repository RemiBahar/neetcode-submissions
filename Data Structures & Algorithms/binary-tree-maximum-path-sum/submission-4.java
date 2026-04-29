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
    private int globalMax = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxPathSumRecursive(root);
        return globalMax;
    }

    public int maxPathSumRecursive(TreeNode root){
        // Base case null node
        if(root == null){
            return 0;
        } 

        // Recursive step
        int leftSum = Math.max(0, maxPathSumRecursive(root.left));
        int rightSum = Math.max(0, maxPathSumRecursive(root.right));

        int pathThroughNode = leftSum + rightSum + root.val;

        globalMax = Math.max(globalMax, pathThroughNode);

        // Return max downward path
        return root.val + Math.max(leftSum, rightSum);
    }
}
