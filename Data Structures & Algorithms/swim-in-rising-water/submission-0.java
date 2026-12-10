class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int time = 0;
        boolean[][] seen = new boolean[n][n];
        Queue<int[]> que = new ArrayDeque<>();

        while(true){
            que.offer(new int[]{0, 0});
            seen[0][0] = true;

            while(!que.isEmpty()){
                int[] cur = que.poll();
                int x = cur[0];
                int y = cur[1];
                if(x == n - 1 && y == n - 1){
                    return time;
                }
                int height = grid[x][y];

                if(x + 1 < n){
                    int next = grid[x + 1][y];
                    if(time >= height && time >= next && !seen[x+1][y]){
                        que.offer(new int[]{x + 1, y});
                        seen[x + 1][y] = true;

                    }
                }
                if(x - 1 >= 0){
                    int next = grid[x - 1][y];
                    if(time >= height && time >= next && !seen[x - 1][y]){
                        que.offer(new int[]{x - 1, y});
                        seen[x - 1][y] = true;

                    }
                }
                if(y + 1 < n){
                    int next = grid[x][y + 1];
                    if(time >= height && time >= next && !seen[x][y + 1]){
                        que.offer(new int[]{x, y + 1});
                        seen[x][y + 1] = true;

                    }
                }
                if(y - 1 >= 0){
                    int next = grid[x][y - 1];
                    if(time >= height && time >= next && !seen[x][y - 1]){
                        que.offer(new int[]{x, y - 1});
                        seen[x][y - 1] = true;
                    }
                }

            }
            for (boolean[] row : seen) {
                Arrays.fill(row, false);
            }
            time++;

        }
        
    }
}
