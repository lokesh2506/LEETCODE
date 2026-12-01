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
    int moves = 0;
    public int distributeCoins(TreeNode root) {
        dfs(root);
        return moves;
    }

    public int dfs(TreeNode root){
        if(root == null){
            return 0;
        }

        int left = dfs(root.left);
        int right = dfs(root.right);
        // this things will go till end of the nodes

        moves += Math.abs(left) + Math.abs(right);
        // |-1| + |-1| = 2

        return root.val + left + right - 1;

        // if you are in the last node mean left and right is zero bcoz null and last node value it selft null so 0-1 = -1

        //-1 ->  which mean we need 1 coin needed

        // in the first[3] left and right we get  -1 for both
    }
}