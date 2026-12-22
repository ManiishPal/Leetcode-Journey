
class Solution {
    public ListNode oddEvenList(ListNode head) {

        if (head == null) {
            return head;
        }

        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();

        ListNode curr = head;
        int pos = 1;

        while (curr != null) {

            if (pos % 2 == 1) {
                odd.add(curr.val);
            } else {
                even.add(curr.val);
            }

            curr = curr.next;
            pos++;
        }

        curr = head;

        for (int val : odd) {
            curr.val = val;
            curr = curr.next;
        }

        for (int val : even) {
            curr.val = val;
            curr = curr.next;
        }

        return head;
    }
}
