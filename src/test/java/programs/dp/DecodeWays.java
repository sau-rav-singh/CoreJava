package programs.dp;

/**
 * LeetCode 91: Decode Ways
 * A message containing letters from A-Z can be encoded into numbers using the following mapping:
 * 'A' -> "1", 'B' -> "2", ... 'Z' -> "26"
 * Given a string s containing only digits, return the number of ways to decode it.
 */
public class DecodeWays {

    public int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }
        
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        
        for (int i = 2; i <= n; i++) {
            int oneDigit = Integer.parseInt(s.substring(i - 1, i));
            int twoDigits = Integer.parseInt(s.substring(i - 2, i));
            
            if (oneDigit >= 1 && oneDigit <= 9) {
                dp[i] += dp[i - 1];
            }
            
            if (twoDigits >= 10 && twoDigits <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        
        return dp[n];
    }

    public static void main(String[] args) {
        DecodeWays solution = new DecodeWays();
        
        // Test cases
        System.out.println("Ways to decode '12': " + solution.numDecodings("12")); // 2
        System.out.println("Ways to decode '226': " + solution.numDecodings("226")); // 3
        System.out.println("Ways to decode '06': " + solution.numDecodings("06")); // 0
    }
}
