package programs.searching;

/**
 * LeetCode 153: Find Minimum in Rotated Sorted Array
 * Given the sorted rotated array nums of unique elements, return the minimum element of this array.
 */
public class FindMinimumRotatedSortedArray {

    public int findMin(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        int left = 0;
        int right = nums.length - 1;
        
        // If array is not rotated
        if (nums[left] < nums[right]) {
            return nums[left];
        }
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            
            if (nums[mid] > nums[right]) {
                // Minimum is in right half
                left = mid + 1;
            } else {
                // Minimum is in left half (including mid)
                right = mid;
            }
        }
        
        return nums[left];
    }

    public static void main(String[] args) {
        FindMinimumRotatedSortedArray solution = new FindMinimumRotatedSortedArray();
        
        // Test cases
        System.out.println("Min in [3,4,5,1,2]: " + solution.findMin(new int[]{3, 4, 5, 1, 2})); // 1
        System.out.println("Min in [4,5,6,7,0,1,2]: " + solution.findMin(new int[]{4, 5, 6, 7, 0, 1, 2})); // 0
        System.out.println("Min in [11,13,15,17]: " + solution.findMin(new int[]{11, 13, 15, 17})); // 11
    }
}
