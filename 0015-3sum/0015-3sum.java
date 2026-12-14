class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);  // [-4, -1, -1, 0, 1, 2];
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < n - 2; i++){
            if(i > 0 && nums[i-1] == nums[i]){
                continue;
            }
            int first = nums[i];
            int start = i + 1;
            int end = n - 1;

            while(start < end){
                ArrayList<Integer> list = new ArrayList<>();
                int sum = first + nums[start] + nums[end];
                if (sum == 0){
                    list.add(first);
                    list.add( nums[start]);
                    list.add( nums[end]);
                    res.add(list); 

                    while(start < end && nums[start] == nums[start+1]) start++;
                    while(start < end && nums[end] == nums[end -1 ]) end--;
                }
                if(sum > 0){
                    end--;
                }
                else{
                    start++;
                }
            }
        }
        return res;
    }
}