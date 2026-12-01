/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();

        preOrder(root,sb);

        return sb.toString();
    }

    public void preOrder(TreeNode root, StringBuilder sb){
        if(root == null){
            sb.append("null,");
            return;
        }

        sb.append(root.val).append(",");

        preOrder(root.left,sb);
        preOrder(root.right,sb);
    }
    // "1,2,null,null,3,4,null,null,5,null,null"

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String [] nodes = data.split(",");
        Queue<String> queue = new LinkedList<>();

        for(String node : nodes){
            queue.offer(node);
        }

        return buildTree(queue);
    }

    public TreeNode buildTree(Queue<String> queue){
        String top = queue.poll();

        if(top.equals("null")){
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(top));

        root.left = buildTree(queue);

        root.right = buildTree(queue);

        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));