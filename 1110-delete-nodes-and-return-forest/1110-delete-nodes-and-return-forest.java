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
    Set<Integer> set = new HashSet<>();
    List<TreeNode> ans = new  ArrayList<>();
    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        
        for(int num : to_delete){
            set.add(num);
        }

        if(!set.contains(root.val)){
            addRoot(root);// add a whole root in the list first
        }

        deleteRoot(root); // delete the node in the set

        return ans;
    }

    // add a node deleting node in the list
    public void addRoot(TreeNode root){
        if(root == null){
            return;
        }

        ans.add(root);
    }


    public TreeNode deleteRoot(TreeNode root){
        if(root == null){
            return null;
        }

        // check for sub trees
        root.left = deleteRoot(root.left);
        root.right = deleteRoot(root.right);

        if(set.contains(root.val)){
            addRoot(root.left);

            addRoot(root.right);

            return null; 
             // make the curr node as null after adding his child
        }


        return root;
    }
    
}