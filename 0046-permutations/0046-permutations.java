class Solution {
        List<List<Integer>> ans = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
    public List<List<Integer>> permute(int[] nums) {
        solve(nums, new ArrayList<>());

        return ans;
    }
    
    private void solve(int [] nums, List<Integer> list ){
        if(list.size() == nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i = 0; i< nums.length; i++){
            int curr = nums[i];

            if(!set.contains(curr)){
                set.add(curr);
                list.add(curr);
                solve(nums, list);

                set.remove(curr);
                list.remove(list.size() -1);
            }

        }
    }
}