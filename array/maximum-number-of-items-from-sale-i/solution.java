class Solution {
    int dp[][][];
    private int solve(int i, int[][] items, int flag, int[] divisors, int k, int n) {
        if (i == n) {
            return 0;
        }
        
        if (dp[i][k][flag] != -1) return dp[i][k][flag];
        int ans = solve(i + 1, items, 1, divisors, k, n);
        if (k >= items[i][1]) {
            ans = Math.max(ans, 1 + (flag == 1 ? divisors[i] : 0) + solve(i, items, 0, divisors, k - items[i][1], n));
        }

        return dp[i][k][flag] = ans;
    }
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] divisors = new int[n];

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                if (items[j][0] % items[i][0] == 0) {
                    count++;
                }
            }
            divisors[i] = count;
        }
        
        dp = new int[n + 1][budget + 5][3];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= budget; j++) {
                for (int k = 0; k < 2; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }

        return solve(0, items, 1, divisors, budget, n);
    }
}