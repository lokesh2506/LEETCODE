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
    int prev = 0;
    public TreeNode bstToGst(TreeNode root) {
        reverseInOrder(root);

        return root;
    }

    public void reverseInOrder(TreeNode root){
        if(root == null){
            return;
        }

        reverseInOrder(root.right);

        root.val += prev;

        prev = root.val;

        reverseInOrder(root.left);
    }
}