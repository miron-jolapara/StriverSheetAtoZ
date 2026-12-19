class Solution {
    public ListNode flattenLinkedList(ListNode head) {
        if (head == null || head.next == null)
            return head;

        ListNode mergedHead = flattenLinkedList(head.next);

        return merge(head, mergedHead);
    }

    private ListNode merge(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while (a != null && b != null) {
            if (a.val <= b.val) {
                curr.child = a;
                a = a.child;
            } else {
                curr.child = b;
                b = b.child;
            }

            curr = curr.child;
            curr.next = null;
        }

        curr.child = (a != null) ? a : b;

        return dummy.child;
    }
}