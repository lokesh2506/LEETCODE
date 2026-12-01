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
    public int countNodes(TreeNode root) {
        if(root == null){
            return 0;
        }

        int leftHeight = getLeftHeight(root);
        int rightHeight = getRightHeight(root);

        if(leftHeight == rightHeight){
            return (1<<rightHeight) -1;
        }

        return 1 + countNodes(root.left) +countNodes(root.right);

    }


    // we are geting heights bcoz nodes are filled always from thr left -> right
    public int getLeftHeight(TreeNode root){
        int height = 0;

        while(root != null){
            root = root.left;
            height++;
        }

        return height;
    }

    public int getRightHeight(TreeNode root){
        int height = 0;

        while(root != null){
            root = root.right;
            height++;
        }

        return height;
    }
}