class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int [] dp = new int[n + 1];     // 
        Arrays.fill(dp, -1);
        return check(cost, n ,dp);
    }

    private int check(int[] cost, int idx, int [] dp){
        if( idx <= 1 ) return 0;    // no cost if start from 0 or 1;

        if(dp[idx ] != -1){
            return dp[idx];
        }
        int takeOneStep = check(cost, idx -1, dp) + cost[idx - 1];  // take first stair as first step

        int takeTwoStep = check(cost, idx -2 , dp) + cost[idx - 2];  // take second stair as second

        return dp[idx] = Math.min(takeOneStep, takeTwoStep);
    }
}