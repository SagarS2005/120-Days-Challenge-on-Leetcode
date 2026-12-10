class Solution {
    List<List<Integer>> res = new ArrayList<>();
    Map<Integer, Integer> map = new HashMap();
    int n;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        for(int i: candidates){
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        n = candidates.length;

        solve(0, candidates, target, new ArrayList<>());
        return res;
    }

    private void solve(int start, int[] nums, int target, List<Integer> list){
        if(target < 0) return;

        if( target == 0){
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i= start; i < n; i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;
            int curr = nums[i];
            if(map.get(curr) <= 0){
                continue;
            }
            map.put(curr, map.get(curr) -1);    // reducing freq;
            
            list.add(curr);

            solve(i, nums, target - curr, list);

            map.put(curr, map.get(curr) + 1);
            list.remove(list.size() -1);
        }
    }
}