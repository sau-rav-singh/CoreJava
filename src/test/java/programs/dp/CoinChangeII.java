package programs.dp;

/**
 * LeetCode 518: Coin Change II
 * You are given an integer array coins representing coins of different denominations
 * and an integer amount representing a total amount of money.
 * Return the number of combinations that make up that amount.
 */
public class CoinChangeII {

    public int change(int amount, int[] coins) {
        if (amount < 0 || coins == null || coins.length == 0) {
            return amount == 0 ? 1 : 0;
        }
        
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }
        
        return dp[amount];
    }

    public static void main(String[] args) {
        CoinChangeII solution = new CoinChangeII();
        
        // Test cases
        System.out.println("Ways to make 5 with [1,2,5]: " + 
            solution.change(5, new int[]{1, 2, 5})); // 4
        System.out.println("Ways to make 3 with [2]: " + 
            solution.change(3, new int[]{2})); // 0
        System.out.println("Ways to make 10 with [10]: " + 
            solution.change(10, new int[]{10})); // 1
    }
}
