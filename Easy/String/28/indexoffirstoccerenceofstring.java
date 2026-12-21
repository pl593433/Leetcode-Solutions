class Solution {
    public int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);
    }
}

public class indexoffirstoccerenceofstring {


    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test Case 1: Standard match
        String haystack1 = "sadbutsad";
        String needle1 = "sad";
        System.out.println("Test 1 Output: " + solution.strStr(haystack1, needle1)); // Expected: 0

        // Test Case 2: No match
        String haystack2 = "leetcode";
        String needle2 = "leeto";
        System.out.println("Test 2 Output: " + solution.strStr(haystack2, needle2)); // Expected: -1

        // Test Case 3: Match in the middle
        String haystack3 = "hello";
        String needle3 = "ll";
        System.out.println("Test 3 Output: " + solution.strStr(haystack3, needle3)); // Expected: 2
    }




} 
