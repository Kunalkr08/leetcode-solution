class Solution {
    private int solve(int n) {
        int res = 0;
        while (n > 0) {
            res += n % 10;
            n = n / 10;
        }

        return res;
    }
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        Map<Integer, List<Integer>> mp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int val = solve(nums[i]);
            if(!mp.containsKey(val)) {
                mp.put(val, new ArrayList<>());
            }
            mp.get(val).add(i);
        }
        
        long ans = 0;
        for (int i = 0; i < n; i++) {
            List<Integer> li = mp.get(solve(nums[i]));

            int lo = 0, hi = li.size() - 1;
            int id = li.size();
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                if (li.get(mid) - i >= d) {
                    hi = mid - 1;
                    id = mid;
                }
                else {
                    lo = mid + 1;
                }
            }

            if (id < li.size()) ans += (long)(li.size() - id);
        }

        return ans;
    }
}