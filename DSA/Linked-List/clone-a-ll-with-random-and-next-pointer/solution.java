class Solution {
    public ListNode copyRandomList(ListNode head) {
        if (head == null)
            return null;

        // Step 1: Insert copied nodes after original nodes
        ListNode curr = head;

        while (curr != null) {
            ListNode copy = new ListNode(curr.val);
            copy.next = curr.next;
            curr.next = copy;
            curr = copy.next;
        }

        // Step 2: Assign random pointers
        curr = head;

        while (curr != null) {
            if (curr.random != null)
                curr.next.random = curr.random.next;

            curr = curr.next.next;
        }

        // Step 3: Separate original and copied lists
        curr = head;
        ListNode dummy = new ListNode(0);
        ListNode copyTail = dummy;

        while (curr != null) {
            ListNode copy = curr.next;

            curr.next = copy.next;
            copyTail.next = copy;
            copyTail = copy;

            curr = curr.next;
        }

        return dummy.next;
    }
}