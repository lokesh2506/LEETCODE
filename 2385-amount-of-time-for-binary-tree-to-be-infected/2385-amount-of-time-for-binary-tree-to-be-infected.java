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
    TreeNode startNode = null;
    Map<TreeNode,TreeNode> parent = new HashMap<>();

    public void buildParent(TreeNode root, TreeNode par,int start){
        if(root == null){
            return ;
        }

        parent.put(root,par);

        if(root.val == start){
            startNode = root;
        }

        buildParent(root.left, root,start);

        buildParent(root.right, root, start);
    }

    public int amountOfTime(TreeNode root, int start) {
        if(root == null){
            return 0;
        }

        // build child-> parent
        buildParent(root,null,start);

        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        queue.offer(startNode);
        visited.add(startNode);

        int time = -1;
        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i=0;i<size;i++){
                TreeNode curr = queue.poll();

                if(curr.left != null && !visited.contains(curr.left)){
                    queue.offer(curr.left);
                    visited.add(curr.left);
                }

                if(curr.right != null && !visited.contains(curr.right)){
                    queue.offer(curr.right);
                    visited.add(curr.right);
                }

                // add a parent
                TreeNode p = parent.get(curr);

                if(p != null && !visited.contains(p)){
                    queue.offer(p);
                    visited.add(p);
                }
            }

            time++;
        }

        return time;
    }
}