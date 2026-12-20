
class Solution {
    public String predictPartyVictory(String senate) {

        int n = senate.length();

        boolean[] active = new boolean[n];

        for (int i = 0; i < n; i++) {
            active[i] = true;
        }

        int remaining = n;

        while (remaining > 0) {

            int radiant = 0;
            int dire = 0;

            for (int i = 0; i < n; i++) {
                if (active[i]) {
                    if (senate.charAt(i) == 'R') {
                        radiant++;
                    } else {
                        dire++;
                    }
                }
            }

            if (radiant == 0) return "Dire";
            if (dire == 0) return "Radiant";

            for (int i = 0; i < n; i++) {

                if (!active[i]) continue;

                char current = senate.charAt(i);

                for (int j = 1; j <= n; j++) {

                    int next = (i + j) % n;

                    if (active[next] &&
                        senate.charAt(next) != current) {

                        active[next] = false;
                        remaining--;
                        break;
                    }
                }
            }
        }

        return "";
    }
}
