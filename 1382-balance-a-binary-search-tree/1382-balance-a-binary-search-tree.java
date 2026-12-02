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
    public void inorder(TreeNode root , List<Integer> vals){
        if(root == null){
            return;
        }

        inorder(root.left,vals);
        vals.add(root.val);
        inorder(root.right,vals);
    }

    public TreeNode build(List<Integer> vals, int start,int end){
        if(start > end){
            return null;
        }

        int mid = start + (end - start)/2;

        TreeNode root = new TreeNode(vals.get(mid));

        root.left = build(vals,start,mid-1);

        root.right = build(vals,mid+1,end);

        return root;
    }
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> vals = new ArrayList<>();
        inorder(root,vals);

        return build(vals,0,vals.size()-1);
    }
}