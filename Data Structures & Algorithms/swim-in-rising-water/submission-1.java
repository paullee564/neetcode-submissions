class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] seen = new boolean[n][n];

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );

        pq.offer(new int[]{0, 0, grid[0][0]});
        seen[0][0] = true;

        int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        };

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();

            int x = cur[0];
            int y = cur[1];
            int time = cur[2];

            if (x == n - 1 && y == n - 1) {
                return time;
            }

            for (int[] dir : directions) {
                int nx = x + dir[0];
                int ny = y + dir[1];

                if (nx < 0 || nx >= n ||
                    ny < 0 || ny >= n ||
                    seen[nx][ny]) {
                    continue;
                }

                int nextTime = Math.max(time, grid[nx][ny]);

                pq.offer(new int[]{nx, ny, nextTime});
                seen[nx][ny] = true;
            }
        }

        return -1;
    }
}