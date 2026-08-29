package programs.dp;

/**
 * LeetCode 32: Longest Valid Parentheses
 * Given a string containing just the characters '(' and ')',
 * return the length of the longest valid (well-formed) parentheses substring.
 */
public class LongestValidParentheses {

    public int longestValidParentheses(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int n = s.length();
        int[] dp = new int[n];
        int maxLength = 0;
        
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == ')') {
                if (s.charAt(i - 1) == '(') {
                    dp[i] = (i >= 2 ? dp[i - 2] : 0) + 2;
                } else if (i - dp[i - 1] > 0 && s.charAt(i - dp[i - 1] - 1) == '(') {
                    dp[i] = dp[i - 1] + (i - dp[i - 1] >= 2 ? dp[i - dp[i - 1] - 2] : 0) + 2;
                }
                maxLength = Math.max(maxLength, dp[i]);
            }
        }
        
        return maxLength;
    }

    public static void main(String[] args) {
        LongestValidParentheses solution = new LongestValidParentheses();
        
        // Test cases
        System.out.println("Longest valid parentheses in '(()': " + 
            solution.longestValidParentheses("(()")); // 2
        System.out.println("Longest valid parentheses in ')()())': " + 
            solution.longestValidParentheses(")()())")); // 4
        System.out.println("Longest valid parentheses in '': " + 
            solution.longestValidParentheses("")); // 0
    }
}
