class Solution {
    static void rotate(int[] nums, int k) {
        
        int b[]=new int[nums.length];
        for(int i=0; i<nums.length; i++){
            b[(i+k)%nums.length]=nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            nums[i] = b[i];
        }
       
    }
}