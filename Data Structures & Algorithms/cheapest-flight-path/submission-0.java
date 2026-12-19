class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] costs = new int[n];
        Arrays.fill(costs, Integer.MAX_VALUE);
        costs[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] temp = costs.clone();

            for (int[] flight : flights) {
                int from = flight[0];
                int to = flight[1];
                int cost = flight[2];

                if (costs[from] == Integer.MAX_VALUE) {
                    continue;
                }

                if (costs[from] + cost < temp[to]) {
                    temp[to] = costs[from] + cost;
                }
            }

            costs = temp;
        }

        if (costs[dst] == Integer.MAX_VALUE) {
            return -1;
        }

        return costs[dst];
    }
}