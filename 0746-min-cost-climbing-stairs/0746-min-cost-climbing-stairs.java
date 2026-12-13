class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int dp[] = new int[n + 1];
        Arrays.fill(dp, -1);
        return check( n, cost, dp);
    }

    private int check( int n, int [] cost, int []dp){
        // if(n <= 1) {
        //     return 0;
        // }

        dp[0] = 0;
        dp[1] = 0;

        // if(dp[n] != -1){
        //     return dp[n];
        // }
        
        // int first = check(n - 1, cost, dp) + cost[n - 1];

        // int second = check(n - 2, cost, dp) + cost[n - 2];
        int i = 2;
        while(i <= n){
            dp[i] = Math.min(dp[i - 1] + cost[i -1], dp[i-2] + cost[i - 2]);
            i++;
        }

        // dp[n] = Math.min(first, second);
        return dp[n];
    }
}