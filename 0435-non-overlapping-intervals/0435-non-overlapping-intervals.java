class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        int n = intervals.length;
        int removals = 0;

        int lastEnd = intervals[0][1];

        for (int i = 1; i < n; i++) {

            if (intervals[i][0] < lastEnd) {
                // Overlapping: remove current interval
                removals++;
            } 
            else {
                // Non-overlapping: keep current interval
                lastEnd = intervals[i][1];
            }
        }

        return removals;
    }
}