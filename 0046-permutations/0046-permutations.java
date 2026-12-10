class Solution {
    List<List<Integer>> res = new ArrayList<>();
    int n;

    public List<List<Integer>> permute(int[] nums) {
        n = nums.length;
        solve(0, nums);
        return res;
    }

    private void solve(int idx, int[] nums) {
        if (idx == n) {
            List<Integer> list = new ArrayList<>();
            for (int num : nums) {
                list.add(num);
            }
            res.add(list);
            return;
        }

        for (int i = idx; i < n; i++) {
            swap(nums, i, idx);
            solve(idx + 1, nums);
            swap(nums, i, idx); // Backtrack
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
