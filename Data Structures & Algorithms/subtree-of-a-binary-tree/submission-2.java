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
       public boolean isSubtree(TreeNode root, TreeNode subRoot){
        // Bascase exit false if root null
        if(root == null){
            return false;
        }

        // Basecase: exit if equal
        boolean areEqual = isSameTree(root, subRoot);

        if(areEqual){
            return true;
        }

        // Recursive step check left and right
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }           

    public boolean isSameTree(TreeNode p, TreeNode q){
        // Base case both null so true
        if(p == null && q == null){
            return true;
        } 
        // Base case one null so false
        else if (p == null || q == null){
            return false;
        }

        // Recursive step
        boolean leftSame = isSameTree(p.left, q.left);
        boolean rightSame = isSameTree(p.right, q.right);

        // Combine results
        return leftSame && rightSame && (p.val == q.val);
    }
}
