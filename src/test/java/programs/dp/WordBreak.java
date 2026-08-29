package programs.dp;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LeetCode 139: Word Break
 * Given a string s and a dictionary of strings wordDict, return true if s can be segmented
 * into a space-separated sequence of one or more dictionary words.
 */
public class WordBreak {

    public boolean wordBreak(String s, List<String> wordDict) {
        if (s == null || s.length() == 0) {
            return true;
        }
        
        Set<String> wordSet = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        
        return dp[n];
    }

    public static void main(String[] args) {
        WordBreak solution = new WordBreak();
        
        // Test cases
        System.out.println("Word break 'leetcode' with ['leet','code']: " + 
            solution.wordBreak("leetcode", List.of("leet", "code"))); // true
        System.out.println("Word break 'applepenapple' with ['apple','pen']: " + 
            solution.wordBreak("applepenapple", List.of("apple", "pen"))); // true
        System.out.println("Word break 'catsandog' with ['cats','dog','sand','and','cat']: " + 
            solution.wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat"))); // false
    }
}
