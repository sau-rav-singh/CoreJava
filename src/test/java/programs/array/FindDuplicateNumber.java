package programs.array;

/**
 * LeetCode 287: Find the Duplicate Number
 * Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.
 * There is only one repeated number in nums, return this repeated number.
 * You must solve the problem without modifying the array nums and uses only constant extra space.
 */
public class FindDuplicateNumber {

    // Floyd's Tortoise and Hare (Cycle Detection)
    public int findDuplicate(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        // Phase 1: Find the intersection point of the two runners
        int tortoise = nums[0];
        int hare = nums[0];
        
        do {
            tortoise = nums[tortoise];
            hare = nums[nums[hare]];
        } while (tortoise != hare);
        
        // Phase 2: Find the entrance to the cycle
        tortoise = nums[0];
        
        while (tortoise != hare) {
            tortoise = nums[tortoise];
            hare = nums[hare];
        }
        
        return hare;
    }

    public static void main(String[] args) {
        FindDuplicateNumber solution = new FindDuplicateNumber();
        
        // Test cases
        System.out.println("Duplicate in [1,3,4,2,2]: " + 
            solution.findDuplicate(new int[]{1, 3, 4, 2, 2})); // 2
        System.out.println("Duplicate in [3,1,3,4,2]: " + 
            solution.findDuplicate(new int[]{3, 1, 3, 4, 2})); // 3
    }
}
