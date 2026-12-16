
class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder(s);

        int i = 0;

        while (i < sb.length()) {

            if (sb.charAt(i) == '*') {

                int j = i - 1;

                while (j >= 0 && sb.charAt(j) == '*') {
                    j--;
                }

                sb.deleteCharAt(i);
                sb.deleteCharAt(j);

                i = j;
            } 
            else {
                i++;
            }
        }

        return sb.toString();
    }
}
