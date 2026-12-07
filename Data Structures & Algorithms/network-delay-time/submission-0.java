class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        List<List<int[]>> graph = new ArrayList<>();
        for(int i = 0; i < n + 1; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] time: times){
            int source = time[0];
            int target = time[1];
            graph.get(source).add(new int[]{target, time[2]});
        }
        
        int[] distances = new int[n + 1];
        for(int i = 0; i < distances.length; i++){
            distances[i] = Integer.MAX_VALUE;
        }
        distances[k] = 0;
        int[] prev = new int[n + 1];
        Queue<int[]> que = new PriorityQueue<>(
    (a, b) -> Integer.compare(a[1], b[1]));

        que.offer(new int[]{k, 0});


        while(!que.isEmpty()){
            int[] entry = que.poll();
            int cur = entry[0];
            int dist = entry[1];
            for (int[] edge : graph.get(cur)) {
                int neighbor = edge[0];
                int weight = edge[1];
                int d = distances[cur] + weight;

                if(d < distances[neighbor]){
                    distances[neighbor] = d;
                    prev[neighbor] = cur;
                    que.offer(new int[]{neighbor, d});


                }
            }
        }
        int max = 0;
        for(int i = 1; i < distances.length; i++){
            int num = distances[i];
            if (num == Integer.MAX_VALUE) {
                return -1;
            }
            if(num > max){
                max = num;
            }
        }
        return max;
    }
}
