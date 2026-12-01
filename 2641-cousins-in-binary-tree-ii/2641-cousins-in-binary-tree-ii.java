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
    public TreeNode replaceValueInTree(TreeNode root) {
        if(root == null){
            return null;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        // initially root has no sibiling so zero only always
        root.val = 0;

        while(!queue.isEmpty()){
            int size = queue.size();

            // Sum all the next level value and add that root back to the queue
            int levelSum = 0;
            for(int i=0;i<size;i++){
                TreeNode curr = queue.poll();

                if(curr.left != null){
                    levelSum += curr.left.val;
                }

                if(curr.right != null){
                    levelSum += curr.right.val;
                } // 1+10+7 = 18

                queue.offer(curr); // add it back for the sibiling sum
            }


            for(int i=0;i<size;i++){
                TreeNode curr = queue.poll();

                int siblingSum = 0;

                if(curr.left!= null){
                    siblingSum += curr.left.val;
                }

                if(curr.right!= null){
                    siblingSum += curr.right.val;
                }

                // if you are in 4 we add only 1 and 10 = 11


                if(curr.left!= null){
                    curr.left.val = levelSum - siblingSum;
                    queue.offer(curr.left); // 18-11 = 7
                }

                if(curr.right!= null){
                    curr.right.val = levelSum - siblingSum;
                    queue.offer(curr.right);
                }
            }
        }


        return root;
    }
}