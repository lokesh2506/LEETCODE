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
    int max = 0;
    public int maxSumBST(TreeNode root) {
        findMaxSum(root);
        return max;
    }

    //int[]{isBST(0/1), largest, smallest, sum}
    public int[] findMaxSum(TreeNode root){
        if(root == null){
            return new int[]{1,Integer.MIN_VALUE,Integer.MAX_VALUE,0};
        }

        int [] left = findMaxSum(root.left);
        int [] right = findMaxSum(root.right);

        boolean isBST = left[0] == 1 && right[0] == 1 && left[1] < root.val && root.val < right[2];

        int sum = root.val + left[3] + right[3];

        if(isBST){
            max = Math.max(max,sum);
        }

        return new int[]{isBST ? 1:0, Math.max(root.val,right[1]),Math.min(root.val,left[2]),sum};
    }
}