class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue <Integer> pq = new PriorityQueue<>(); // By default Min Heap

        for(int num : nums){
            if(pq.size() < k){
                pq.offer(num);  // it will take O(k log k)
            }

            else if(pq.peek() < num){   // it will take O((n -k) logK )
                pq.poll();
                pq.offer(num);
            }
        }

        // Total Complexity : O(K logK) + O((n- K) log K) => O(K logK + n log K - k log K) =  n log K

        return pq.peek();
    }
}