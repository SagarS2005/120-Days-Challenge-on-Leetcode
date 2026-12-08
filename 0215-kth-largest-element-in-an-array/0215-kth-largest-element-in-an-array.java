class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue <Integer> pq = new PriorityQueue<>(); // By default Min Heap

        for(int num : nums){
            if(pq.size() < k){
                pq.offer(num);  // it will take O(n log n)
            }

            else if(pq.peek() < num){
                pq.poll();
                pq.offer(num);
            }
        }

        return pq.peek();
    }
}