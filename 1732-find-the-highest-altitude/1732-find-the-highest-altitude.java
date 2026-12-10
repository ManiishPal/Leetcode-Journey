
class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int maxAltitude = 0;

        for (int i = 0; i <= n; i++) {
            int altitude = 0;

            for (int j = 0; j < i; j++) {
                altitude += gain[j];
            }

            maxAltitude = Math.max(maxAltitude, altitude);
        }

        return maxAltitude;
    }
}
