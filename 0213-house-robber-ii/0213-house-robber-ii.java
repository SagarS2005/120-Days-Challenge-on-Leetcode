class Solution {
    public int rob(int[] nums) {
        if(nums.length == 0) return 0;
        if(nums.length == 1) return nums[0];
        int n = nums.length -1;

        int dp[] = new int[n+1];
        Arrays.fill(dp, -1);
        int skipLast = check( n-1, 0, nums, dp) ;   // skip last  index by starting from 0 and ending at n-1

        Arrays.fill(dp, -1);    
        int skipFirst = check ( n, 1, nums, dp);    //skip first and run till n

        return Math.max(skipFirst, skipLast);
    }

    private int check( int idx, int start, int[] nums, int [] dp){
        if(idx < start){
            return 0;
        }

        if(dp[idx] != -1){
            return dp[idx];
        }

        int take = check(idx - 2, start, nums, dp) + nums[idx];
        int skip = check(idx - 1, start, nums, dp);

        dp[idx] = Math.max(take, skip);
        return dp[idx];

    }
}