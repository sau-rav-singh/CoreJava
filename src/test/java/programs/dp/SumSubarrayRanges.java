package programs.dp;

/**
 * LeetCode 2104: Sum of Subarray Ranges
 * You are given an integer array nums. The range of a subarray of nums is the difference between
 * the largest and smallest element in the subarray. Return the sum of all subarray ranges of nums.
 */
public class SumSubarrayRanges {

    public long subArrayRanges(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int n = nums.length;
        long sum = 0;
        
        for (int i = 0; i < n; i++) {
            int min = nums[i];
            int max = nums[i];
            
            for (int j = i; j < n; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                sum += max - min;
            }
        }
        
        return sum;
    }

    public static void main(String[] args) {
        SumSubarrayRanges solution = new SumSubarrayRanges();
        
        // Test cases
        System.out.println("Sum of subarray ranges for [1,2,3]: " + 
            solution.subArrayRanges(new int[]{1, 2, 3})); // 4
        System.out.println("Sum of subarray ranges for [1,3,3]: " + 
            solution.subArrayRanges(new int[]{1, 3, 3})); // 4
        System.out.println("Sum of subarray ranges for [4,-2,-3,4,1]: " + 
            solution.subArrayRanges(new int[]{4, -2, -3, 4, 1})); // 59
    }
}
