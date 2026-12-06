class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int carry = 0;

        // chạy khi còn chữ số ở l1, l2, HOẶC còn số nhớ
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            tail.next = new ListNode(sum % 10); // chữ số hàng hiện tại
            tail = tail.next;
            carry = sum / 10;                   // số nhớ sang hàng kế
        }

        return dummy.next;
    }
}