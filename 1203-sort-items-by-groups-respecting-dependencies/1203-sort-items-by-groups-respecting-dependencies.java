class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
         for(int i = 0; i < n; i++) {
            if(group[i] == -1) {
                group[i] = m++;
            }
        }

        ArrayList<ArrayList<Integer>> itemGraph = new ArrayList<>();
        ArrayList<ArrayList<Integer>> groupGraph = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int itemIndegree[] = new int[n];
        int groupIndegree[] = new int[m];

        for(int i = 0; i < n; i++) {
            for(int j : beforeItems.get(i)) {

                itemGraph.get(j).add(i);
                itemIndegree[i]++;

                if(group[j] != group[i]) {
                    groupGraph.get(group[j]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);

        if(itemOrder.size() != n) {
            return new int[0];
        }
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);

        if(groupOrder.size() != m) {
            return new int[0];
        }
        ArrayList<ArrayList<Integer>> map = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            map.add(new ArrayList<>());
        }

        for(int i : itemOrder) {
            map.get(group[i]).add(i);
        }
        int ans[] = new int[n];
        int k = 0;

        for(int g : groupOrder) {
            for(int i : map.get(g)) {
                ans[k++] = i;
            }
        }

        return ans;
    }

    List<Integer> topoSort(ArrayList<ArrayList<Integer>> graph, int indegree[], int n) {

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()) {
            int curr = q.poll();

            ans.add(curr);

            for(int next : graph.get(curr)) {
                indegree[next]--;

                if(indegree[next] == 0) {
                    q.add(next);
                }
            }
        }

        return ans;
    }
}