package programs.strings;

import java.util.Stack;

/**
 * LeetCode 844: Backspace String Compare
 * Given two strings s and t, return true if they are equal when both are typed into empty text editors.
 * '#' means a backspace character.
 */
public class BackspaceStringCompare {

    // Approach 1: Using Stack
    public boolean backspaceCompareWithStack(String s, String t) {
        return buildString(s).equals(buildString(t));
    }
    
    private String buildString(String str) {
        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            if (c != '#') {
                stack.push(c);
            } else if (!stack.isEmpty()) {
                stack.pop();
            }
        }
        return new String(stack.toString());
    }

    // Approach 2: Two Pointers (O(1) space)
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;
        
        while (i >= 0 || j >= 0) {
            i = getNextValidChar(s, i);
            j = getNextValidChar(t, j);
            
            if (i >= 0 && j >= 0 && s.charAt(i) != t.charAt(j)) {
                return false;
            }
            
            if ((i >= 0) != (j >= 0)) {
                return false;
            }
            
            i--;
            j--;
        }
        
        return true;
    }
    
    private int getNextValidChar(String str, int index) {
        int backspaceCount = 0;
        while (index >= 0) {
            if (str.charAt(index) == '#') {
                backspaceCount++;
            } else if (backspaceCount > 0) {
                backspaceCount--;
            } else {
                break;
            }
            index--;
        }
        return index;
    }

    public static void main(String[] args) {
        BackspaceStringCompare solution = new BackspaceStringCompare();
        
        // Test cases
        System.out.println("ab#c and adzc: " + solution.backspaceCompare("ab#c", ("adzc"))); // true
        System.out.println("ab## and c#d#: " + solution.backspaceCompare("ab##", "c#d#")); // true
        System.out.println("a#c and b: " + solution.backspaceCompare("a#c", "b")); // false
    }
}
