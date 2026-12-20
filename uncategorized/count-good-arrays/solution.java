class Solution {
    int dp[][];
    int mod = 1000000007;
    private int solve(int i, int prev, int[] nums, int n) {
        if (i == n) {
            return 1;
        }
        
        if (dp[i][prev + 100] != -1) return dp[i][prev + 100] % mod;
        int ans = 0;
        if (prev - 1 >= 1 && prev - 1 <= Math.min(nums[i], 100)) {
            ans = (ans + solve(i + 1, prev - 1, nums, n)) % mod;
        }
        if (prev >= 1 && prev <= Math.min(nums[i], 100)) {
            ans = (ans + solve(i + 1, prev, nums, n)) % mod;
        }
        if (prev + 1 >= 1 && prev + 1 <= Math.min(nums[i], 100)) {
            ans = (ans + solve(i + 1, prev + 1, nums, n)) % mod;
        }


        return dp[i][prev + 100] = ans % mod;
    }
    public int countGoodArrays(int[] nums) {
        int n = nums.length;
        
        int ans = 0;
        dp = new int[n + 1][210];
        for (int j = 0; j <= n; j++) {
            for (int k = 0; k <= 209; k++) {
                dp[j][k] = -1;
            }
        }
        for (int i = 1; i <= nums[0]; i++) {
            ans = (ans + solve(1, i, nums, n)) % mod;
        }

        return ans % mod;
    }
}