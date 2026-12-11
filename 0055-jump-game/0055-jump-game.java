class Solution {
    public boolean canJump(int[] nums) {
        Boolean memo[] = new Boolean[10001];
        return check(0, nums, memo);
    }

    private boolean check(int idx, int[] nums, Boolean[] memo){
        if(idx >= nums.length -1) return true;
        if (memo[idx] != null) return memo[idx];

        for(int i = 1 ; i <= nums[idx] ; i++){
            if(check(idx + i, nums, memo)){
                memo[idx] = true;
                return true;
            }
        }
        return memo[idx] =false;
    }
}