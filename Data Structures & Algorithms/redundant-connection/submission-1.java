class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];

            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        for (int i = n - 1; i >= 0; i--) {
            boolean[] reachable = new boolean[n + 1];

            dfs(graph, edges[i], 1, reachable);

            boolean connected = true;

            for (int j = 1; j <= n; j++) {
                if (!reachable[j]) {
                    connected = false;
                    break;
                }
            }

            if (connected) {
                return edges[i];
            }
        }

        return new int[]{-1, -1};
    }

    public void dfs(List<List<Integer>> graph, int[] edge,
                    int node, boolean[] reachable) {
        int a = edge[0];
        int b = edge[1];

        reachable[node] = true;

        for (int neighbor : graph.get(node)) {
            if (reachable[neighbor]) {
                continue;
            }

            if ((node == a && neighbor == b) ||
                (node == b && neighbor == a)) {
                continue;
            }

            dfs(graph, edge, neighbor, reachable);
        }
    }
}