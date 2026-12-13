import java.util.Arrays;

class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        if (n == 1) return nums[0];

        // Case 1: Exclude the last house -> consider indices [0 ... n - 2]
        int[] dp1 = new int[n];
        Arrays.fill(dp1, -1);
        int ans1 = check(n - 2, 0, nums, dp1);

        // Case 2: Exclude the first house -> consider indices [1 ... n - 1]
        int[] dp2 = new int[n];
        Arrays.fill(dp2, -1);
        int ans2 = check(n - 1, 1, nums, dp2);

        return Math.max(ans1, ans2);
    }

    private int check(int idx, int start, int[] nums, int[] dp) {
        // Stop once we go past the allowed starting house
        if (idx < start) {
            return 0;
        }

        if (dp[idx] != -1) {
            return dp[idx];
        }

        int take = check(idx - 2, start, nums, dp) + nums[idx];
        int skip = check(idx - 1, start, nums, dp);

        dp[idx] = Math.max(take, skip);
        return dp[idx];
    }
}
