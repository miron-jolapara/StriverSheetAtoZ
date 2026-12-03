class Solution {
    public ListNode deleteHead(ListNode node) {
        if (node == null)
            return null;

        return node.next;
    }
}