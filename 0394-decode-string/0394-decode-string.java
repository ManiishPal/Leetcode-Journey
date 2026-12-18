
class Solution {
    public String decodeString(String s) {

        while (s.contains("]")) {

            int close = s.indexOf(']');
            int open = s.lastIndexOf('[', close);

            int i = open - 1;

            while (i >= 0 && Character.isDigit(s.charAt(i))) {
                i--;
            }

            int k = Integer.parseInt(
                s.substring(i + 1, open)
            );

            String str = s.substring(open + 1, close);

            StringBuilder decoded = new StringBuilder();

            for (int j = 0; j < k; j++) {
                decoded.append(str);
            }

            s = s.substring(0, i + 1)
                + decoded
                + s.substring(close + 1);
        }

        return s;
    }
}
