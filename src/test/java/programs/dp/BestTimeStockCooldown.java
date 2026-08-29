package programs.dp;

/**
 * LeetCode 309: Best Time to Buy and Sell Stock with Cooldown
 * You are given an array prices where prices[i] is the price of a given stock on the ith day.
 * Find the maximum profit you can achieve. You may complete as many transactions as you like
 * with the following restriction: After you sell your stock, you cannot buy stock on the next day.
 */
public class BestTimeStockCooldown {

    public int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) {
            return 0;
        }
        
        int n = prices.length;
        int[] buy = new int[n];
        int[] sell = new int[n];
        int[] rest = new int[n];
        
        buy[0] = -prices[0];
        sell[0] = Integer.MIN_VALUE;
        rest[0] = 0;
        
        for (int i = 1; i < n; i++) {
            buy[i] = Math.max(rest[i - 1] - prices[i], buy[i - 1]);
            sell[i] = buy[i - 1] + prices[i];
            rest[i] = Math.max(rest[i - 1], sell[i - 1]);
        }
        
        return Math.max(sell[n - 1], rest[n - 1]);
    }

    public static void main(String[] args) {
        BestTimeStockCooldown solution = new BestTimeStockCooldown();
        
        // Test cases
        System.out.println("Max profit for [1,2,3,0,2]: " + 
            solution.maxProfit(new int[]{1, 2, 3, 0, 2})); // 3
        System.out.println("Max profit for [1]: " + 
            solution.maxProfit(new int[]{1})); // 0
    }
}
