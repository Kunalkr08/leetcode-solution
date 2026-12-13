class Solution {
    int m;
    int[] primes;
    int[][] dp;
    Set<Integer> st = new HashSet<>();
    private void findPrime() {
        for (int i = 2; i * i <= m; i++) {
            if (primes[i] == 0) continue;
            for (int j = i * i; j <= m; j += i) {
                primes[j] = 0;
            }
        }

        for (int i = 2; i <= m; i++) {
            if (primes[i] == 1) {
                st.add(i);
            }
        }
    }

    private int solve(int i, int prev, int[] nums, int n) {
        if (i >= n) return 0;
        
        if (dp[i][prev + 1] != -1) return dp[i][prev + 1];

        int ans = solve(i + 1, prev, nums, n);
        if (prev == -1 || st.contains(Math.abs(nums[i] - nums[prev]))) {
            ans = Math.max(ans, 1 + solve(i + 1, i, nums, n));
        }

        return dp[i][prev + 1] = ans;
    }
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        
        for (int i = 0; i < n; i++) {
            m = Math.max(m, nums[i]);
        }
        
        m += 5;
        primes = new int[m + 5];
        for (int i = 0; i <= m; i++) {
            primes[i] = 1;
        }
        findPrime();
               
        dp = new int[1005][1005];
        for (int i = 0; i < 1005; i++) {
            for (int j = 0; j < 1005; j++) {
                dp[i][j] = -1;
            }
        }
        return solve(0, -1, nums, n);
    }
}