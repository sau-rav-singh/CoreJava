package programs.strings;

/**
 * LeetCode 424: Longest Repeating Character Replacement
 * You are given a string s and an integer k. You can choose any character of the string
 * and change it to any other uppercase English character. You can perform this operation at most k times.
 * Return the length of the longest substring containing the same letter after performing the above operations.
 */
public class LongestRepeatingCharacterReplacement {

    public int characterReplacement(String s, int k) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int[] count = new int[26];
        int maxCount = 0;
        int maxLength = 0;
        int left = 0;
        
        for (int right = 0; right < s.length(); right++) {
            count[s.charAt(right) - 'A']++;
            maxCount = Math.max(maxCount, count[s.charAt(right) - 'A']);
            
            // If window size - maxCount > k, shrink window
            while (right - left + 1 - maxCount > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }
            
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }

    public static void main(String[] args) {
        LongestRepeatingCharacterReplacement solution = new LongestRepeatingCharacterReplacement();
        
        // Test cases
        System.out.println("Longest repeating char replacement for 'ABAB', k=2: " + 
            solution.characterReplacement("ABAB", 2)); // 4
        System.out.println("Longest repeating char replacement for 'AABABBA', k=1: " + 
            solution.characterReplacement("AABABBA", 1)); // 4
    }
}
