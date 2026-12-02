/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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
    public TreeNode sortedListToBST(ListNode head) {

        return build(head);

    }

    public TreeNode build(ListNode head){
        if(head == null){
            return null;
        }

        // Single node
        if (head.next == null) {
            return new TreeNode(head.val);
        }

        ListNode fast = head;
        ListNode slow = head;

        ListNode prev = null;

        while(fast != null && fast.next != null){
            fast = fast.next.next;

            prev = slow;
            slow = slow.next;
        }

        // now break into 2 list 
        if(prev != null){
            prev.next = null;
        }

        // slow is the mid
        TreeNode root = new TreeNode(slow.val);

        root.left = build(head);

        root.right = build(slow.next);
        // slow.next bcoz slow is the mid

        return root;

    }
}
