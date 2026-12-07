class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] time : times) {
            graph.get(time[0]).add(new int[]{time[1], time[2]});
        }

        int[] distances = new int[n + 1];
        Arrays.fill(distances, Integer.MAX_VALUE);
        distances[k] = 0;

        Queue<int[]> que = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        que.offer(new int[]{k, 0});

        while (!que.isEmpty()) {
            int[] entry = que.poll();
            int cur = entry[0];
            int dist = entry[1];

            if (dist > distances[cur]) {
                continue;
            }

            for (int[] edge : graph.get(cur)) {
                int neighbor = edge[0];
                int weight = edge[1];
                int d = dist + weight;

                if (d < distances[neighbor]) {
                    distances[neighbor] = d;
                    que.offer(new int[]{neighbor, d});
                }
            }
        }

        int max = 0;

        for (int i = 1; i <= n; i++) {
            if (distances[i] == Integer.MAX_VALUE) {
                return -1;
            }

            max = Math.max(max, distances[i]);
        }

        return max;
    }
}