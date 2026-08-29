package programs.dp;

/**
 * LeetCode 97: Interleaving String
 * Given strings s1, s2, and s3, find whether s3 is formed by an interleaving of s1 and s2.
 */
public class InterleavingString {

    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1 == null || s2 == null || s3 == null) {
            return false;
        }
        
        int m = s1.length();
        int n = s2.length();
        
        if (m + n != s3.length()) {
            return false;
        }
        
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        
        // Initialize first row (s2 only)
        for (int j = 1; j <= n; j++) {
            dp[0][j] = dp[0][j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
        }
        
        // Initialize first column (s1 only)
        for (int i = 1; i <= m; i++) {
            dp[i][0] = dp[i - 1][0] && s1.charAt(i - 1) == s3.charAt(i - 1);
        }
        
        // Fill the DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                dp[i][j] = (dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1)) ||
                           (dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1));
            }
        }
        
        return dp[m][n];
    }

    public static void main(String[] args) {
        InterleavingString solution = new InterleavingString();
        
        // Test cases
        System.out.println("Is 'aadbbcbcac' interleaving of 'aabcc' and 'dbbca': " + 
            solution.isInterleave("aabcc", "dbbca", "aadbbcbcac")); // true
        System.out.println("Is 'aadbbbaccc' interleaving of 'aabcc' and 'dbbca': " + 
            solution.isInterleave("aabcc", "dbbca", "aadbbbaccc")); // false
    }
}
