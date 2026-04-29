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
    int counter = 1;
    int result = -1;
    int foundAt = -1;

    public int kthSmallest(TreeNode root, int k) {
        // Reset variables
        result = -1;
        counter = 1;
        foundAt = -1;

        // Find kth smallest 
        kthSmallestRecursive(root, k);

        // Return
        return result;
    }

    public int kthSmallestRecursive(TreeNode node, int k){
        // Base case - null node
        if(node == null){
            return -1;
        }

        // Base case - solution found
        if(foundAt != -1){
            return -1;
        }

        // Traverse left
        kthSmallestRecursive(node.left, k);

        // Base-case: found kth smallest
        if(counter == k){
            result = node.val;
            foundAt = counter;
        }

        counter++;

        // Right
        return kthSmallestRecursive(node.right, k);
    }
}
