import java.util.*;

class Solution {
    public int maxEvents(int[][] events) {
        // 1. Sort events by startDay ascending
        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));

        // 2. Min-Heap to store endDays of all currently active events
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        int day = events[0][0];
        int count = 0;

        int i = 0;
        int n = events.length;
        //  Keep going while items remain in array OR heap
        while( i < n || !minHeap.isEmpty() ){

            // If no events present in minHeap then, fast-forward 'day' to the next event's startDay of events array 
            if (minHeap.isEmpty()) {
               day = events[i][0];
            }
            // Add all events that start on or before 'day' into the heap
            while( i < n && events[i][0] <= day) {

                // push only end day, so that pop the event which have early finish day 
                minHeap.offer(events[i][1]);
                i++;
            }
            

            // Greedily attend the active event that expires earliest
            if(!minHeap.isEmpty()){
                minHeap.poll(); // attended
                count++;
            }
            
            day++;  // MOVE to the next day


            // pop all the events which have already expired 
            while( !minHeap.isEmpty() && minHeap.peek() < day){
                minHeap.poll();
            }

        }
        return count;

        
    }
}
