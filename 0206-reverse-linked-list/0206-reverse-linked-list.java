
class Solution {
    public ListNode reverseList(ListNode head) {

        ArrayList<Integer> list = new ArrayList<>();

        ListNode current = head;

        // Store all values
        while (current != null) {
            list.add(current.val);
            current = current.next;
        }

        // Replace values in reverse order
        current = head;

        for (int i = list.size() - 1; i >= 0; i--) {
            current.val = list.get(i);
            current = current.next;
        }

        return head;
    }
}
