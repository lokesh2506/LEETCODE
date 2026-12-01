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
    Map<Integer,Integer> inOrdMap = new HashMap<>(); 

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // store all the inorder in the map

        for(int i=0;i<inorder.length;i++){
            inOrdMap.put(inorder[i],i); // value and index
        }

        return build(preorder,0,inorder.length - 1);
    }   

    public TreeNode build(int[] preorder,int start,int end){
        if (start > end) {
            return null;
        }

        // first value in the preorder is root
        int rootVal = preorder[preIndex];
        preIndex++;
        TreeNode root = new TreeNode(rootVal);

        int mid = inOrdMap.get(rootVal);
        //[9] [15,20,7]

        root.left = build(preorder,start,mid - 1);
        root.right = build(preorder,mid+1,end);

        return root;
    }
}