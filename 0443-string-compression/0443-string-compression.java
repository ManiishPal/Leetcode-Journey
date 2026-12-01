
class Solution {
    public int compress(char[] chars) {

        int n = chars.length;
        char[] result = new char[n];
        int i = 0;
        int k = 0;

        while (i < n) {
            char current = chars[i];
            int count = 0;

            while (i < n && chars[i] == current) {
                count++;
                i++;
            }

            result[k++] = current;

            if (count > 1) {
                String num = String.valueOf(count);

                for (int j = 0; j < num.length(); j++) {
                    result[k++] = num.charAt(j);
                }
            }
        }

        // Copy compressed result back
        for (int j = 0; j < k; j++) {
            chars[j] = result[j];
        }

        return k;
    }
}
