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
    int maxLength = 0;
    public int longestZigZag(TreeNode root) {
        zigZagLen(root,true,0);
        zigZagLen(root,false,0);

        return maxLength;
    }

    public void zigZagLen(TreeNode root, boolean goLeft, int length){
        if(root == null){
            return;
        }

        maxLength = Math.max(maxLength,length);

        if(goLeft){
            // go to left now and go right
            zigZagLen(root.left, false,length+1);


            // start a new poistion form right
            zigZagLen(root.right,true,1);
            // bcoz subtree can be zigzag like in the image
        }else{
            zigZagLen(root.right,true,length + 1);

            zigZagLen(root.left,false,1);
        }
    }
}