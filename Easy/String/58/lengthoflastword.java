class Solution {
    public int lengthOfLastWord(String s) {
        int length = 0;
        int i = s.length() - 1;

        // 1. Skip trailing spaces
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        // 2. Count the characters of the last word
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }

        return length;
    }
}


public class lengthoflastword {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test cases
        String s1 = "Hello World";
        String s2 = "   fly me   to   the moon  ";
        String s3 = "luffy is still joyboy";

        System.out.println("Output 1: " + solution.lengthOfLastWord(s1)); // 5
        System.out.println("Output 2: " + solution.lengthOfLastWord(s2)); // 4
        System.out.println("Output 3: " + solution.lengthOfLastWord(s3)); // 6
    }
}



