package programs.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 438: Find All Anagrams in a String
 * Given two strings s and p, return an array of all the start indices of p's anagrams in s.
 */
public class FindAllAnagramsInString {

    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        
        if (s == null || p == null || s.length() < p.length()) {
            return result;
        }
        
        int[] pCount = new int[26];
        int[] sCount = new int[26];
        
        // Initialize pCount and first window
        for (int i = 0; i < p.length(); i++) {
            pCount[p.charAt(i) - 'a']++;
            sCount[s.charAt(i) - 'a']++;
        }
        
        // Check first window
        if (Arrays.equals(pCount, sCount)) {
            result.add(0);
        }
        
        // Slide the window
        for (int i = p.length(); i < s.length(); i++) {
            // Remove leftmost character
            sCount[s.charAt(i - p.length()) - 'a']--;
            // Add new character
            sCount[s.charAt(i) - 'a']++;
            
            // Check if current window is an anagram
            if (Arrays.equals(pCount, sCount)) {
                result.add(i - p.length() + 1);
            }
        }
        
        return result;
    }

    public static void main(String[] args) {
        FindAllAnagramsInString solution = new FindAllAnagramsInString();
        
        // Test cases
        System.out.println("Anagrams of 'abc' in 'cbaebabacd': " + 
            solution.findAnagrams("cbaebabacd", "abc")); // [0, 6]
        System.out.println("Anagrams of 'ab' in 'abab': " + 
            solution.findAnagrams("abab", "ab")); // [0, 1, 2]
    }
}
