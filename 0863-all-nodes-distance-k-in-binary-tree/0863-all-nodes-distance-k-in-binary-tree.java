/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans = new ArrayList<>();

        if(root == null){
            return ans;
        }

        // Step 1 we need to build a prent child map in level order wise
        Map<TreeNode,TreeNode> parent = new HashMap<>();
        buildParent(root,null,parent);

        // step 2  travel from upward and downward - from both side
        Queue<TreeNode> queue = new LinkedList<>();
        Stack<TreeNode> visited = new Stack<>();

        queue.offer(target);
        visited.push(target);
        // why we are pushing the traet means from that we go downward and upward
        //  5 -> 6 and 2   5-> 3 get  from the map

        int distance = 0;
        while(!queue.isEmpty()){  // [5]
            int size = queue.size();

            if(distance == k){
                while(!queue.isEmpty()){
                    ans.add(queue.poll().val);
                }

                return ans;
            }

            for(int i=0;i<size;i++){
                TreeNode curr = queue.poll(); // 5
                
                if(curr.left != null && !visited.contains(curr.left)){ 
                    queue.offer(curr.left);
                    visited.push(curr.left);
                }
                // 5 -> 6

                if(curr.right != null && !visited.contains(curr.right)){ 
                    queue.offer(curr.right);
                    visited.push(curr.right);
                }
                // 5 -> 2 [6,2]


                TreeNode p = parent.get(curr); // 5 -> 3

                if(p != null && !visited.contains(p)){
                    queue.offer(p);
                    visited.push(p);
                }

            }
            distance++;  //5-> 6,2,3   -> distance traveled 1
        }


        return ans;
    }

    public void buildParent(TreeNode root,TreeNode par, Map<TreeNode,TreeNode> parent){

        if(root == null){
            return;
        }

        parent.put(root,par); // 3-> null

        buildParent(root.left, root, parent); // 5 -> 3

        buildParent(root.right, root, parent); // 1 -> 3

    }
}