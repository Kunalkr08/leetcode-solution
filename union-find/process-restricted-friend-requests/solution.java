
class Solution {
    class DSU {
        int[] parent;
        int[] size;
        int n;

        DSU(int n) {
            this.n = n;
            this.parent = new int[n + 1];
            this.size = new int[n + 1];

            for (int i = 0; i <= n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int node) {
            if (parent[node] == node) return node;
            return parent[node] = find(parent[node]);
        }

        void connect(int _u, int _v) {
            int u = find(_u);
            int v = find(_v);

            if (u == v) return;

            if (size[u] > size[v]) {
                parent[v] = u;
                size[u] += size[v];
            } else {
                parent[u] = v;
                size[v] += size[u];
            }
        }
    }

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {
        int m = requests.length;
        DSU d = new DSU(n);
        boolean[] ans = new boolean[m];

        for (int i = 0; i < m; i++) {

            int u = d.find(requests[i][0]);
            int v = d.find(requests[i][1]);

            if (u == v) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check restrictions before connecting
            for (int j = 0; j < restrictions.length; j++) {

                int p = d.find(restrictions[j][0]);
                int q = d.find(restrictions[j][1]);

                if ((p == u && q == v) ||
                    (p == v && q == u)) {

                    valid = false;
                    break;
                }
            }

            // Connect only if no restriction is violated
            if (valid) {
                d.connect(u, v);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}
