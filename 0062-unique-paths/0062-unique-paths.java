class Solution {
    public int uniquePaths(int m, int n) {
        int dp[][] = new int[m][n];

        return check(m-1, n-1, dp);
    }

    private int check(int row, int col, int[][]dp){
        if(row == 0 || col == 0){ // first row  or first column is start row and column therefore no cost
            return 1;
        }

        if(dp[row][col] != 0){  // already visited
            return dp[row][col];
        } 

        dp[row][col] = check(row -1, col , dp) + check(row, col -1, dp);

        return dp[row][col];

        
    }
}