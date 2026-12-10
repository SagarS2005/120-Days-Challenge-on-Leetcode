class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        solve( 0,candidates, target, new ArrayList<>());
        return res;
    }

    private void solve( int start, int[] nums, int target, List<Integer> list){
        if(target < 0) return;

        if(target == 0){
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i = start; i< nums.length; i++){
            int curr = nums[i];
            list.add(curr);

            solve(i, nums, target - curr, list);   // 2,2,2,2
            list.remove(list.size() -1);
        }
    }
}