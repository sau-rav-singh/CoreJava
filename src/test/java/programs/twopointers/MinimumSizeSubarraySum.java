package programs.twopointers;

/**
 * LeetCode 209: Minimum Size Subarray Sum
 * Given an array of positive integers nums and a positive integer target,
 * return the minimal length of a subarray whose sum is greater than or equal to target.
 * If there is no such subarray, return 0.
 */
public class MinimumSizeSubarraySum {

    public int minSubArrayLen(int target, int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int minLength = Integer.MAX_VALUE;
        int left = 0;
        int sum = 0;
        
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            
            // Shrink the window as much as possible while sum >= target
            while (sum >= target) {
                minLength = Math.min(minLength, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }
        
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static void main(String[] args) {
        MinimumSizeSubarraySum solution = new MinimumSizeSubarraySum();
        
        // Test cases
        System.out.println("Min subarray length for target=7, nums=[2,3,1,2,4,3]: " + 
            solution.minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3})); // 2
        System.out.println("Min subarray length for target=4, nums=[1,4,4]: " + 
            solution.minSubArrayLen(4, new int[]{1, 4, 4})); // 1
        System.out.println("Min subarray length for target=11, nums=[1,1,1,1,1,1,1,1]: " + 
            solution.minSubArrayLen(11, new int[]{1, 1, 1, 1, 1, 1, 1, 1})); // 0
    }
}
