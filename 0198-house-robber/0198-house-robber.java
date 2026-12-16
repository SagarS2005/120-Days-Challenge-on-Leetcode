class Solution {
    public int rob(int[] nums) {
        int n = nums.length  -1;
        int dp[] = new int[n+1];
        Arrays.fill(dp, -1);
        return check(nums, n, dp);
    }

    private int check(int [] nums, int idx, int [] dp){
        // if(idx < 0){
        //     return ans; 
        // }

        // int takeHouse  = check(nums, idx -2, ans + nums[idx]); // take 
        // int skipCurrHouse = check(nums, idx -1, ans );

        // return Math.max(takeHouse, skipCurrHouse);

        if(idx < 0){
            return 0;
        }

        if(dp[idx] != -1){
            return dp[idx];
        }

        int takeHouse  = check(nums, idx -2, dp ) + nums[idx]; 
        int skipCurrHouse = check(nums, idx -1, dp );

        dp[idx] = Math.max(takeHouse, skipCurrHouse);
        return dp[idx];
    }
}