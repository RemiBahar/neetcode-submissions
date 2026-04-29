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
    public boolean isValidBST(TreeNode root) {
        // Edge case - null root
        if(root == null){
            return true;
        }

        return isValidBST(root, null, null);
    }

    public boolean isValidBST(TreeNode node, Integer min, Integer max){
        // Base case: null node
        if(node == null){
            return true;
        }
  
        // Return result
        if(
            (min != null && node.val <= min) ||
            (max != null && node.val >= max)){

                return false;
            }


        return isValidBST(node.left, min, node.val) && isValidBST(node.right, node.val, max);
    }

}
