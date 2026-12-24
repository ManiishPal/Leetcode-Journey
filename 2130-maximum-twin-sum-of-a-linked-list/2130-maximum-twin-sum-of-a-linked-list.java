
import java.util.ArrayList;

class Solution {
    public int pairSum(ListNode head) {

        ArrayList<Integer> arr = new ArrayList<>();

        // Store linked list values
        ListNode current = head;

        while (current != null) {
            arr.add(current.val);
            current = current.next;
        }

        // Two pointers
        int left = 0;
        int right = arr.size() - 1;

        int maxSum = 0;

        while (left < right) {

            int sum = arr.get(left) + arr.get(right);

            maxSum = Math.max(maxSum, sum);

            left++;
            right--;
        }

        return maxSum;
    }
}
