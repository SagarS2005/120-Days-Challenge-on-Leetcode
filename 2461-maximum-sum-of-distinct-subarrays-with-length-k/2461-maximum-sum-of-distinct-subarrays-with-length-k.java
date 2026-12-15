class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        // note : nums[i] and nums.length both can go 10^5 , meean we have to store max 10^5* 10^5 = 10^10 integer 
        
        long currentSum = 0; 
        long max = 0;

        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < k ; i++){
            currentSum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) +1);
        }
        
        // check dupliacate, if window size == k , then no duplicate present
        if(map.size() == k){
            max = currentSum;
        }

        for(int i = k; i< nums.length;  i++){
            int removedElement = nums[i - k];
            map.put(removedElement, map.get(removedElement) -1);

            if(map.get(removedElement) == 0){
                map.remove(removedElement);
            }

            currentSum -= removedElement;

            // Add current Element
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            currentSum += nums[i];
            
            if(map.size() == k){
                max = Math.max(max, currentSum);
            }
        }
        return max;
    }
}