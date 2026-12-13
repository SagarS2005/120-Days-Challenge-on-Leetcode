class Solution {
    public int rob(int[] nums) {
        int n = nums.length-1;
        int dp[] = new int[n + 1];
        Arrays.fill(dp, -1);
        return check(n, nums, dp);
    }

    private int check(int n, int[] nums, int [] dp){
        if(n < 0){
            return 0;
        }

        if(dp[n] != -1){
            return dp[n];
        }

        int taken = check( n - 2, nums, dp) + nums[n];  //  previous valid house
        int skip = check( n -1 , nums, dp);   // skiping the current house (n)

        dp[n] = Math.max(taken,  skip);
        return dp[n];

    }
}