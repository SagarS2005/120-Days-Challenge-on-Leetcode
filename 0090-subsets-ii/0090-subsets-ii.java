class Solution {
    List<List<Integer>> res = new ArrayList<>();
    int n ;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        n = nums.length;
        Arrays.sort(nums);
        solve(0, nums, new ArrayList<>());
        return res;
    }

    private void solve(int idx, int[] nums, List<Integer> list){
        if(idx == n){
            res.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[idx]);
        solve(idx + 1, nums, list);

        list.remove(list.size() -1);
        
        int i = idx +1;
        while( i < n && nums[i] == nums[idx]){
            i++;
        }

        solve(i, nums, list);

    }
}