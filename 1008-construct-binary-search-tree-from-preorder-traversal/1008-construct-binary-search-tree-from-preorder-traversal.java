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
    int preIndex = 0;
    public TreeNode bstFromPreorder(int[] preorder) {
        return buildFromPreOrder(preorder,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }

    public TreeNode buildFromPreOrder(int[] preorder,int min,int max){
        if(preIndex == preorder.length){
            return null;
        }

        int val = preorder[preIndex];

        // Check whether the value belongs in this range
        if (val <= min || val >= max) {
            return null;
        }


        TreeNode root = new TreeNode(preorder[preIndex]);
        preIndex++;

        root.left = buildFromPreOrder(preorder,min,root.val);
        root.right = buildFromPreOrder(preorder,root.val,max);

        return root;
    }
}