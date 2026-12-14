class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode temp = head;

        while (curr != null) {
            ListNode newNode = new ListNode(curr.val);
            newNode.next = prev;
            prev = newNode;
            curr = curr.next;
        }

        while (temp != null) {
            if (temp.val != prev.val) {
                return false;
            }
            temp = temp.next;
            prev = prev.next;
        }

        return true;
    }
}
