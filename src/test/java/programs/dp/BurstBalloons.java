package programs.dp;

/**
 * LeetCode 312: Burst Balloons
 * You are given n balloons, indexed from 0 to n - 1. Each balloon is painted with a number on it.
 * If you burst the ith balloon, you will get nums[i - 1] * nums[i] * nums[i + 1] coins.
 * Return the maximum coins you can collect by bursting the balloons optimally.
 */
public class BurstBalloons {

    public int maxCoins(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int n = nums.length;
        int[] extended = new int[n + 2];
        extended[0] = 1;
        extended[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            extended[i + 1] = nums[i];
        }
        
        int[][] dp = new int[n + 2][n + 2];
        
        for (int len = 1; len <= n; len++) {
            for (int left = 0; left <= n - len; left++) {
                int right = left + len + 1;
                for (int k = left + 1; k < right; k++) {
                    dp[left][right] = Math.max(dp[left][right],
                        extended[left] * extended[k] * extended[right] + dp[left][k] + dp[k][right]);
                }
            }
        }
        
        return dp[0][n + 1];
    }

    public static void main(String[] args) {
        BurstBalloons solution = new BurstBalloons();
        
        // Test cases
        System.out.println("Max coins for [3,1,5,8]: " + 
            solution.maxCoins(new int[]{3, 1, 5, 8})); // 167
        System.out.println("Max coins for [1,5]: " + 
            solution.maxCoins(new int[]{1, 5})); // 10
    }
}
