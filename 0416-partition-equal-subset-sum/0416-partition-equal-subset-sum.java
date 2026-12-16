class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for(int i : nums){
            totalSum += i;
        }

        // if target is odd then there is no chance to get partition  array into equal length;
        if( totalSum % 2 != 0){
            return false;
        }  

        int target = totalSum/2;
        int n = nums.length;

        int [][] dp = new int[n][target+1];
        
        // 2. Initialize dp with -1 so 0 means "false" and -1 means "unvisited"
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return check( n -1, target, nums, dp);
    }

    private boolean check(int idx, int target, int[] nums, int[][] dp){
        if(target == 0){
            return  true;
        }

        if( idx < 0){
            return false;
        }

        if(dp[idx][target] != -1){      // visited
            return dp[idx][target] == 1;
        }

        boolean take = false;

        if(nums[idx] <= target){
            take = check(idx -1, target -  nums[idx] , nums, dp);
        }

        boolean skip = check(idx -1, target , nums, dp);

        dp[idx][target] = (take || skip) ? 1 : 0;
        return dp[idx][target] == 1;    // target is true 
    }
}