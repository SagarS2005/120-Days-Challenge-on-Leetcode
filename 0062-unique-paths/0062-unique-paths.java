class Solution {
    public int uniquePaths(int m, int n) {
        int dp[][] = new int[m][n]; // for storing the previously calculated cell
        return countPaths(m-1 ,n-1, dp);
    }

    private int countPaths(int row, int col, int [][] dp){
        if(row == 0 || col == 0) return 1;
        
        if(dp[row][col] != 0){
            return dp[row][col];
        }

        dp[row][col] = countPaths(row -1, col, dp) + countPaths(row, col-1, dp);
        return dp[row][col];
    }
}