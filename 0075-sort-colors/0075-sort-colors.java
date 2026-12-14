class Solution {
    public void sortColors(int[] nums) {
        if(nums.length == 0) return;

        int zeros = 0;
        int i = 0;
        int end = nums.length -1;

        while(i <= end) {
            if(nums[i] ==0){
                swap(i, zeros, nums);
                zeros++;
                i++;
            }
            else if( nums[i] == 2){
                swap(i, end, nums);
                end--;
            }   
            else{
                i++;
            }
        }
    } 

    private void swap(int i, int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}