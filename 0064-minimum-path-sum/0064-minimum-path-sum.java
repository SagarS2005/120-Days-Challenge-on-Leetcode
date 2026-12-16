class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int dp[][] = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return check(m-1, n-1, grid,dp);
    }

    private int check(int row, int col,  int [][] grid, int[][] dp){
        if(row == 0 && col == 0){   // arrived at destination 
            return grid[0][0];
        }

        if(dp[row][col] != -1){
            return dp[row][col];
        }


        int up = Integer.MAX_VALUE;
        int left = Integer.MAX_VALUE;

        if (row > 0) {
            up = check(row - 1, col, grid, dp) + grid[row][col];
        }
        if (col > 0) {
            left = check(row, col - 1, grid, dp) + grid[row][col];
        }

        dp[row][col] = Math.min(up, left);
        return dp[row][col];
    }
/*
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        return check(m-1, n-1, grid);
    }

    private int check(int row, int col,int[][] grid){

        if(row == 0 && col == 0){
            return grid[row][col];
        }
        
        // if (row < 0 || col < 0) {    // if anything is negative then marks is invalid path
        //     return (int) 1e9; // ✅ Invalid path gets a huge penalty so Math.min ignores it
        // }
        // int up = check(row -1, col, grid) +grid[row][col] ;
        // int left = check(row,  col -1, grid) + grid[row][col];

        int up = Integer.MAX_VALUE;
        int left = Integer.MAX_VALUE;

        if (row > 0) {
            up = check(row - 1, col, grid) + grid[row][col];
        }
        if (col > 0) {
            left = check(row, col - 1, grid) + grid[row][col];
        }


        return Math.min(left, up);
    }
*/
}