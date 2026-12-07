
class Solution {
    public int maxVowels(String s, int k) {

        int count = 0;

        // Count vowels in the first window
        for (int i = 0; i < k; i++) {
            char ch = s.charAt(i);

            if (ch == 'a' || ch == 'e' ||
                ch == 'i' || ch == 'o' ||
                ch == 'u') {
                count++;
            }
        }

        int maxVowels = count;

        // Slide the window
        for (int i = k; i < s.length(); i++) {

            // Remove outgoing character
            char outgoing = s.charAt(i - k);

            if (outgoing == 'a' || outgoing == 'e' ||
                outgoing == 'i' || outgoing == 'o' ||
                outgoing == 'u') {
                count--;
            }

            // Add incoming character
            char incoming = s.charAt(i);

            if (incoming == 'a' || incoming == 'e' ||
                incoming == 'i' || incoming == 'o' ||
                incoming == 'u') {
                count++;
            }

            maxVowels = Math.max(maxVowels, count);
        }

        return maxVowels;
    }
}
