class RecentCounter {

    ArrayList<Integer> requests;

    public RecentCounter() {
        requests = new ArrayList<>();
    }

    public int ping(int t) {

        requests.add(t);

        int count = 0;

        for (int time : requests) {
            if (time >= t - 3000) {
                count++;
            }
        }

        return count;
    }
}