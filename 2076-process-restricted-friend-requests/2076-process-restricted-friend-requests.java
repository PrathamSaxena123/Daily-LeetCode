class Solution {
    private int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int m = requests.length;
        boolean[] ans = new boolean[m];

        for (int i = 0; i < m; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int pu = find(u);
            int pv = find(v);

            if (pu == pv) {
                ans[i] = true;
            } else {
                boolean valid = true;
                for (int[] res : restrictions) {
                    int px = find(res[0]);
                    int py = find(res[1]);
                    if ((pu == px && pv == py) || (pu == py && pv == px)) {
                        valid = false;
                        break;
                    }
                }
                ans[i] = valid;
                if (valid) {
                    parent[pu] = pv;
                }
            }
        }

        return ans;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna