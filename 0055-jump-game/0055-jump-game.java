class Solution {
    public boolean canJump(int[] nums) {
        // Bottom Up approach
        int n = nums.length;
        boolean [] traverse = new boolean[n];

        traverse[0] = true;
        for(int i = 1; i < n; i++){
            for( int j = i -1 ; j >= 0; j--){
                if( traverse[j] && j + nums[j] >= i){
                    traverse[i] = true;
                    break;
                }
            }
        }

        return traverse[n-1];
    }
}