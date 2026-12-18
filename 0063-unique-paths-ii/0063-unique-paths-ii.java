import java.util.Arrays;

class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int row = obstacleGrid.length;
        int col = obstacleGrid[0].length;

        int[][] dp = new int[row][col];
        for (int[] r : dp) {
            Arrays.fill(r, -1); // Distinguish unvisited (-1) from 0 valid paths
        }

        return check(obstacleGrid, row - 1, col - 1, dp);
    }

    private int check(int[][] grid, int row, int col, int[][] dp) {
        // 1. Out of bounds -> 0 paths
        if (row < 0 || col < 0) {
            return 0;
        }
        // 2. Obstacle at current cell -> 0 paths (checked BEFORE (0,0)!)
        if (grid[row][col] == 1) {
            return 0;
        }
        // 3. Reached top-left start with no obstacle -> 1 valid path
        if (row == 0 && col == 0) {
            return 1;
        }
        if (dp[row][col] != -1) {
            return dp[row][col];
        }

        dp[row][col] = check(grid, row - 1, col, dp) + check(grid, row, col - 1, dp);
        return dp[row][col];
    }
}
