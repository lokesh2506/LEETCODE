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
    public boolean isCompleteTree(TreeNode root) {
        if(root == null){
            return true;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);


        while(queue.peek() != null){
            TreeNode top = queue.poll();

            queue.offer(top.left);
            queue.offer(top.right);
        }

        while(!queue.isEmpty() && queue.peek() == null){
            queue.poll();
        }

        return queue.isEmpty();
    }
}