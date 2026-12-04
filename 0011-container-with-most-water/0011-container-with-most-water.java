
import java.util.*;

class Solution {
    public int maxArea(int[] height) {

        int n = height.length;

        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = height[i];
            arr[i][1] = i;
        }

        Arrays.sort(arr, (a, b) ->
            Integer.compare(b[0], a[0])
        );

        int left = n;
        int right = -1;
        int maxArea = 0;

        int i = 0;

        while (i < n) {

            int currentHeight = arr[i][0];

            while (i < n && arr[i][0] == currentHeight) {

                int index = arr[i][1];

                left = Math.min(left, index);
                right = Math.max(right, index);

                i++;
            }

            int width = right - left;

            int area = currentHeight * width;

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}
