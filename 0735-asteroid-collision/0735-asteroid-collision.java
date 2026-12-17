
class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        List<Integer> list = new ArrayList<>();

        for (int asteroid : asteroids) {
            list.add(asteroid);
        }

        boolean collision = true;

        while (collision) {

            collision = false;

            for (int i = 0; i < list.size() - 1; i++) {

                int left = list.get(i);
                int right = list.get(i + 1);

                if (left > 0 && right < 0) {

                    collision = true;

                    if (left < -right) {
                        list.remove(i);
                    }
                    else if (left > -right) {
                        list.remove(i + 1);
                    }
                    else {
                        list.remove(i + 1);
                        list.remove(i);
                    }

                    break;
                }
            }
        }

        int[] result = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}
