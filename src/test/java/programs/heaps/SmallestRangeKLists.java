package programs.heaps;

import java.util.PriorityQueue;

/**
 * LeetCode 632: Smallest Range Covering Elements from K Lists
 * You have k lists of sorted integers in non-decreasing order.
 * Find the smallest range that includes at least one number from each list.
 */
public class SmallestRangeKLists {

    public int[] smallestRange(int[][] nums) {
        if (nums == null || nums.length == 0) {
            return new int[]{0, 0};
        }
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int max = Integer.MIN_VALUE;
        int rangeStart = 0;
        int rangeEnd = Integer.MAX_VALUE;
        
        // Initialize heap with first element from each list
        for (int i = 0; i < nums.length; i++) {
            if (nums[i].length > 0) {
                pq.offer(new int[]{nums[i][0], i, 0});
                max = Math.max(max, nums[i][0]);
            }
        }
        
        while (pq.size() == nums.length) {
            int[] curr = pq.poll();
            int min = curr[0];
            int listIndex = curr[1];
            int elementIndex = curr[2];
            
            // Update range if smaller
            if (max - min < rangeEnd - rangeStart) {
                rangeStart = min;
                rangeEnd = max;
            }
            
            // Move to next element in the same list
            if (elementIndex + 1 < nums[listIndex].length) {
                int nextVal = nums[listIndex][elementIndex + 1];
                pq.offer(new int[]{nextVal, listIndex, elementIndex + 1});
                max = Math.max(max, nextVal);
            }
        }
        
        return new int[]{rangeStart, rangeEnd};
    }

    public static void main(String[] args) {
        SmallestRangeKLists solution = new SmallestRangeKLists();
        
        // Test case
        int[][] nums = {
            {4, 10, 15, 24, 26},
            {0, 9, 12, 20},
            {5, 18, 22, 30}
        };
        int[] result = solution.smallestRange(nums);
        System.out.println("Smallest range: [" + result[0] + ", " + result[1] + "]"); // [20, 24]
    }
}
