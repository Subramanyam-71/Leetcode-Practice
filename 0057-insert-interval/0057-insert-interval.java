import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        int n = intervals.length;
        int i = 0;

        // Store final intervals
        List<int[]> result = new ArrayList<>();

        // Step 1: Add intervals before newInterval
        while (i < n && intervals[i][1] < newInterval[0]) {

            result.add(intervals[i]); // No overlap
            i++;
        }

        // Step 2: Merge overlapping intervals
        while (i < n && intervals[i][0] <= newInterval[1]) {

            // Find minimum starting point
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);

            // Find maximum ending point
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);

            i++;
        }

        // Add merged interval
        result.add(newInterval);

        // Step 3: Add remaining intervals
        while (i < n) {

            result.add(intervals[i]);
            i++;
        }

        // Convert ArrayList to 2D array
        return result.toArray(new int[result.size()][]);
    }
}