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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // Basecase exit if lists empty
        if(preorder.length == 0 || inorder.length == 0){
            return null;
        }

        // Root is first element in preorder
        TreeNode root = new TreeNode(preorder[0]);

        // Find root node in inorder
        int rootIndex = -1;

        for(int index = 0; index < inorder.length; index++){
            if(inorder[index] == preorder[0]){
                rootIndex = index;
                break;
            }
        }

        if(rootIndex == -1){
            return null;
        }

        // Build left subtree
        int[] preorderLeft = Arrays.copyOfRange(preorder, 1, rootIndex + 1); // have rootIndex elements left of root and scanned first element already
        int[] inorderLeft = Arrays.copyOfRange(inorder, 0, rootIndex); // everything left of rootIndex
        root.left = buildTree(preorderLeft, inorderLeft);

        // Build right subtree
        int[] preorderRight = Arrays.copyOfRange(preorder, rootIndex + 1, preorder.length); // have rootIndex elements left of root and scanned first element already
        int[] inorderRight = Arrays.copyOfRange(inorder, rootIndex + 1, inorder.length); // everything left of rootIndex
        root.right = buildTree(preorderRight, inorderRight);

        // Return root
        return root;
    }
}
