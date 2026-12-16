class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;

        int [][]  dp = new int[row][col];
        for(int [] rows : dp){
            Arrays.fill(rows, Integer.MAX_VALUE);
        }

    /*  return check(row-1, col-1, matrix, dp);
        It run only for matrix[2][2] means bottom right column. 
        but we have to check for each column ans return the minimum only. 
        Therefore we need to explore all column using loop.
    */

        int minSum = Integer.MAX_VALUE;
        for (int j = 0; j < col; j++) {
            minSum = Math.min(minSum, check(row - 1, j, matrix, dp));
        }
        return minSum;
    }

    private int check(int row, int col, int[][]matrix, int[][] dp){
        if(row == 0){
            return matrix[0][col];
        }

        if(dp[row][col] != Integer.MAX_VALUE){
            return dp[row][col];
        }

        int diagonal_left = Integer.MAX_VALUE;
        int diagonal_right = Integer.MAX_VALUE;

        int up = Integer.MAX_VALUE;
        if(col < matrix[0].length - 1){     
            diagonal_right = check(row -1, col + 1, matrix, dp) + matrix[row][col];
        }
        if(col > 0){
            diagonal_left = check(row -1, col - 1, matrix, dp) + matrix[row][col];
        }
        if(row > 0){
            up = check(row -1,  col, matrix, dp) + matrix[row][col];
        }

        dp[row][col] = Math.min(up,  Math.min(diagonal_left, diagonal_right));
        return dp[row][col];

    }
}