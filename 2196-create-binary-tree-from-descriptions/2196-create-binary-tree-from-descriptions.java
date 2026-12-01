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
    public TreeNode createBinaryTree(int[][] desc) {
        Map<Integer,TreeNode> nodes = new HashMap<>();
        Set<Integer> children = new HashSet<>();
        
        for(int i=0;i<desc.length;i++){
            int parentVal = desc[i][0];
            int childVal = desc[i][1];
            int isLeft = desc[i][2];

            TreeNode parent = nodes.computeIfAbsent(parentVal, val -> new TreeNode(val));

            TreeNode child = nodes.computeIfAbsent(childVal, val -> new TreeNode(val));

            if(isLeft == 1){
                parent.left = child;
            }else{
                parent.right = child;
            }

            // add a child to a set it will help to return the head
            children.add(childVal);
        }

        for(int node : nodes.keySet()){
            if(!children.contains(node)){
                return nodes.get(node);
            }
        }

        return null;
    }
}