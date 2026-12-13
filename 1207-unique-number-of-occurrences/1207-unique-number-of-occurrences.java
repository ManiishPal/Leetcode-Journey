
class Solution {
    public boolean uniqueOccurrences(int[] arr) {

        int[] freq = new int[2001];

        // Count occurrences
        for (int num : arr) {
            freq[num + 1000]++;
        }

        // Check whether frequencies are unique
        for (int i = 0; i < 2001; i++) {

            if (freq[i] == 0) {
                continue;
            }

            for (int j = i + 1; j < 2001; j++) {

                if (freq[i] == freq[j]) {
                    return false;
                }
            }
        }

        return true;
    }
}
