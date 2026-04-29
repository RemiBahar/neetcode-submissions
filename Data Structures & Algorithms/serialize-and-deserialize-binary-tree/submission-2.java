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

public class Codec {

    int index = 0;

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        // Base case
        if(root == null){
            return "null";
        }

        // Recursive step
        return root.val + "," + serialize(root.left) + "," + serialize(root.right);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        return dfs(data.split(","));
    }

    public TreeNode dfs(String[] data){
        String valStr = data[index];

        // Base case null node
        if(valStr.equals("null")){
            index++;
            return null;
        }

        // Recursive step
        TreeNode node = new TreeNode(Integer.parseInt(valStr));
        
        index++;

        node.left = dfs(data);
        node.right = dfs(data);        

        return node;
    }

}
