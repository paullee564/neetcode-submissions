class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        HashMap<String, PriorityQueue<String>> graph = new HashMap<>();

        for (List<String> ticket : tickets) {
            String from = ticket.get(0);
            String to = ticket.get(1);

            graph.computeIfAbsent(from, key -> new PriorityQueue<>())
                 .offer(to);
        }

        List<String> ans = new ArrayList<>();

        dfs(graph, "JFK", ans);
        Collections.reverse(ans);

        return ans;
    }

    public void dfs(HashMap<String, PriorityQueue<String>> graph,
                    String cur, List<String> ans) {

        PriorityQueue<String> destinations = graph.get(cur);

        while (destinations != null && !destinations.isEmpty()) {
            String next = destinations.poll();
            dfs(graph, next, ans);
        }

        ans.add(cur);
    }
}