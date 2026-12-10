class Solution {
        List<List<Integer>> res = new ArrayList<>();

    private void solve(int i, List<Integer> list, int[] nums ){
        if(i >= nums.length){
            res.add(new ArrayList<>(list));
            return;
        }


        // Include nums[i]
        list.add(nums[i]);
        solve(i + 1, list, nums);

        // Backtrack (undo the choice)
        list.remove(list.size() - 1);

        // Exclude nums[i]
        solve(i + 1, list, nums);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> list = new ArrayList<>();
        solve(0, list, nums);

        return res;
    }
}