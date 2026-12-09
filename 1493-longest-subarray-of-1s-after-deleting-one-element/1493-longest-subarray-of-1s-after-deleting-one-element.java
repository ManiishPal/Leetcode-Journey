
class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Calculate prefix consecutive 1s
        for (int i = 0; i < n; i++) {

            if (nums[i] == 1) {
                prefix[i] = 1;

                if (i > 0) {
                    prefix[i] += prefix[i - 1];
                }
            }
        }

        // Calculate suffix consecutive 1s
        for (int i = n - 1; i >= 0; i--) {

            if (nums[i] == 1) {
                suffix[i] = 1;

                if (i < n - 1) {
                    suffix[i] += suffix[i + 1];
                }
            }
        }

        int maxLength = 0;

        // Try deleting every index
        for (int i = 0; i < n; i++) {

            int left = (i > 0) ? prefix[i - 1] : 0;

            int right = (i < n - 1) ? suffix[i + 1] : 0;

            maxLength = Math.max(maxLength, left + right);
        }

        return maxLength;
    }
}
