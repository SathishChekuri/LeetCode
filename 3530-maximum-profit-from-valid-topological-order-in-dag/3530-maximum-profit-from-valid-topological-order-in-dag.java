class Solution {
    Map<String, Integer> memo = new HashMap<>();
    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
                Arrays.sort(score);
                int ans = 0;
                for (int i = 0; i < n; i++) {
                    ans += score[i] * (i + 1);
                }
                return ans;
            }
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        
        int[] inDegree = new int[n];
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            inDegree[e[1]]++;
        }

        boolean[] visited = new boolean[n];
        return dfs(1, n, adj, inDegree, visited, score);
    }

    private int dfs(int pos, int n, List<List<Integer>> adj, int[] inDegree, boolean[] visited, int[] score) {
        if (pos > n) return 0;

        String key = Arrays.toString(visited);
        if (memo.containsKey(key)) return memo.get(key);

        int best = 0;
        for (int u = 0; u < n; u++) {
            if (!visited[u] && inDegree[u] == 0) {
                visited[u] = true;
                for (int v : adj.get(u)) inDegree[v]--;

                int profit = score[u] * pos + dfs(pos + 1, n, adj, inDegree, visited, score);
                best = Math.max(best, profit);

                for (int v : adj.get(u)) inDegree[v]++;
                visited[u] = false;
            }
        }

        memo.put(key, best);
        return best;
    }
}