
class Solution {
    public ListNode deleteMiddle(ListNode head) {

        if (head.next == null) {
            return null;
        }

        ArrayList<ListNode> list = new ArrayList<>();

        ListNode current = head;

        while (current != null) {
            list.add(current);
            current = current.next;
        }

        int middle = list.size() / 2;

        ListNode previous = list.get(middle - 1);

        previous.next = list.get(middle).next;

        return head;
    }
}
