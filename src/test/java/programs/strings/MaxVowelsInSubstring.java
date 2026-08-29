package programs.strings;

/**
 * LeetCode 1456: Maximum Number of Vowels in a Substring of Given Length
 * Given a string s and an integer k, return the maximum number of vowel letters
 * in any substring of s with length k.
 */
public class MaxVowelsInSubstring {

    public int maxVowels(String s, int k) {
        if (s == null || s.length() < k) {
            return 0;
        }
        
        String vowels = "aeiouAEIOU";
        int maxCount = 0;
        int currentCount = 0;
        
        // Count vowels in first window
        for (int i = 0; i < k; i++) {
            if (vowels.indexOf(s.charAt(i)) != -1) {
                currentCount++;
            }
        }
        maxCount = currentCount;
        
        // Slide the window
        for (int i = k; i < s.length(); i++) {
            // Remove leftmost character
            if (vowels.indexOf(s.charAt(i - k)) != -1) {
                currentCount--;
            }
            // Add new character
            if (vowels.indexOf(s.charAt(i)) != -1) {
                currentCount++;
            }
            maxCount = Math.max(maxCount, currentCount);
        }
        
        return maxCount;
    }

    public static void main(String[] args) {
        MaxVowelsInSubstring solution = new MaxVowelsInSubstring();
        
        // Test cases
        System.out.println("Max vowels in 'abciiidef' with k=3: " + solution.maxVowels("abciiidef", 3)); // 3
        System.out.println("Max vowels in 'aeiou' with k=2: " + solution.maxVowels("aeiou", 2)); // 2
        System.out.println("Max vowels in 'leetcode' with k=3: " + solution.maxVowels("leetcode", 3)); // 2
    }
}
