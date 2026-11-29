class Solution {
    int[] parent;
    int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];

        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean ans[] = new boolean[requests.length];

        for(int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            if(pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean possible = true;

            for(int j = 0; j < restrictions.length; j++) {
                int x = restrictions[j][0];
                int y = restrictions[j][1];

                int px = find(x);
                int py = find(y);

                if((pu == px && pv == py) ||
                   (pu == py && pv == px)) {
                    possible = false;
                    break;
                }
            }

            if(possible) {
                union(pu, pv);
                ans[i] = true;
            }
        }

        return ans;
    }

    int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void union(int x, int y) {
        if(rank[x] < rank[y]) {
            parent[x] = y;
        }
        else if(rank[x] > rank[y]) {
            parent[y] = x;
        }
        else {
            parent[y] = x;
            rank[x]++;
        }
    }
}