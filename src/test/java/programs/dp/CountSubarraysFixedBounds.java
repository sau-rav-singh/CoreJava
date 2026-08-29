package programs.dp;

/**
 * LeetCode 2444: Count Subarrays With Fixed Bounds
 * You are given an integer array nums and two integers minK and maxK.
 * A fixed-bound subarray of nums is a subarray that satisfies the following conditions:
 * - The minimum value in the subarray is equal to minK.
 * - The maximum value in the subarray is equal to maxK.
 * Return the number of fixed-bound subarrays.
 */
public class CountSubarraysFixedBounds {

    public long countSubarrays(int[] nums, int minK, int maxK) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        long result = 0;
        int minPos = -1;
        int maxPos = -1;
        int leftBound = -1;
        
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < minK || nums[i] > maxK) {
                leftBound = i;
                minPos = -1;
                maxPos = -1;
                continue;
            }
            
            if (nums[i] == minK) {
                minPos = i;
            }
            
            if (nums[i] == maxK) {
                maxPos = i;
            }
            
            if (minPos != -1 && maxPos != -1) {
                result += Math.min(minPos, maxPos) - leftBound;
            }
        }
        
        return result;
    }

    public static void main(String[] args) {
        CountSubarraysFixedBounds solution = new CountSubarraysFixedBounds();
        
        // Test cases
        System.out.println("Count subarrays for [1,3,5,2,7,5], minK=1, maxK=5: " + 
            solution.countSubarrays(new int[]{1, 3, 5, 2, 7, 5}, 1, 5)); // 2
        System.out.println("Count subarrays for [1,1,1,1], minK=1, maxK=1: " + 
            solution.countSubarrays(new int[]{1, 1, 1, 1}, 1, 1)); // 10
    }
}
