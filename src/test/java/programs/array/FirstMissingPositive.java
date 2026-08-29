package programs.array;

/**
 * LeetCode 41: First Missing Positive
 * Given an unsorted integer array nums, return the smallest missing positive integer.
 * You must implement an algorithm that runs in O(n) time and uses constant extra space.
 */
public class FirstMissingPositive {

    public int firstMissingPositive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 1;
        }
        
        int n = nums.length;
        
        // Place each number in its correct position if possible
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                swap(nums, i, nums[i] - 1);
            }
        }
        
        // Find the first missing positive
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        
        return n + 1;
    }
    
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        FirstMissingPositive solution = new FirstMissingPositive();
        
        // Test cases
        System.out.println("First missing positive in [1,2,0]: " + 
            solution.firstMissingPositive(new int[]{1, 2, 0})); // 3
        System.out.println("First missing positive in [3,4,-1,1]: " + 
            solution.firstMissingPositive(new int[]{3, 4, -1, 1})); // 2
        System.out.println("First missing positive in [7,8,9,11,12]: " + 
            solution.firstMissingPositive(new int[]{7, 8, 9, 11, 12})); // 1
    }
}
