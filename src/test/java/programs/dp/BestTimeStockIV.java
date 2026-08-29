package programs.dp;

/**
 * LeetCode 188: Best Time to Buy and Sell Stock IV
 * You are given an integer array prices where prices[i] is the price of a given stock on the ith day,
 * and an integer k. Find the maximum profit you can achieve.
 */
public class BestTimeStockIV {

    public int maxProfit(int k, int[] prices) {
        if (prices == null || prices.length == 0 || k <= 0) {
            return 0;
        }
        
        int n = prices.length;
        
        // If k >= n/2, we can make unlimited transactions
        if (k >= n / 2) {
            int maxProfit = 0;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i - 1]) {
                    maxProfit += prices[i] - prices[i - 1];
                }
            }
            return maxProfit;
        }
        
        int[][] dp = new int[k + 1][n];
        
        for (int j = 1; j <= k; j++) {
            int maxDiff = -prices[0];
            for (int i = 1; i < n; i++) {
                dp[j][i] = Math.max(dp[j][i - 1], prices[i] + maxDiff);
                maxDiff = Math.max(maxDiff, dp[j - 1][i] - prices[i]);
            }
        }
        
        return dp[k][n - 1];
    }

    public static void main(String[] args) {
        BestTimeStockIV solution = new BestTimeStockIV();
        
        // Test cases
        System.out.println("Max profit for k=2, prices=[2,4,1]: " + 
            solution.maxProfit(2, new int[]{2, 4, 1})); // 2
        System.out.println("Max profit for k=2, prices=[3,2,6,5,0,3]: " + 
            solution.maxProfit(2, new int[]{3, 2, 6, 5, 0, 3})); // 7
    }
}
