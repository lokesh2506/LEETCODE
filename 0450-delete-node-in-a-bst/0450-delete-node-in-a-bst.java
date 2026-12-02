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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null){
            return null;
        }else if(root.val > key){
            root.left = deleteNode(root.left, key);
        }else if(root.val < key){
            root.right = deleteNode(root.right, key);
        }else{ 
            // (root.val == k)
            
            // check if the delete node in the leaf node means we need to return null if will store in the top postion left or right
            if(root.left == null && root.right == null){
                return null;
            }

            if(root.left == null){
                return root.right;
            }

            if(root.right == null){
                return root.left;
            }

            // if left and right is there measn we need to delet the parent
            // we need to replace the parent with smallest number in the right

            TreeNode successor = root.right;

            while(successor.left != null){
                successor = successor.left; // it will find the min number in the right subtree
            }

            // now we need to chnage the root and successor value
            root.val = successor.val;

            // delete the successor
            root.right = deleteNode(root.right, successor.val);
            // and store the subtree back to right it self
        
        }

        return root;
    }
}