
public class LongestCommenprifix {

    // Function to find the longest common prefix among an array of strings
    public static String longestCommonPrefix(String[] strs) {

        //  Edge case check: if the array is null or empty, return an empty string
        if (strs == null || strs.length == 0) {
            return "";
        }

        //  Assume the first string in the array is the initial common prefix
        String pri = strs[0];

        // Iterate through the rest of the strings starting from index 1
        for (int i = 1; i < strs.length; i++) {

            // 4. Keep trimming the last character of 'pri' until it matches the start of strs[i]
            
            while (strs[i].indexOf(pri) != 0) {
                pri = pri.substring(0, pri.length() - 1);

                // If 'pri' becomes completely empty, there is no common prefix
                if (pri.isEmpty()) {
                    return "";
                }
            }
        }

        //  Return  final common prefix after checking all strings
        return pri;
    }


    public static void main(String[] args) {

        // Test Case 1: Common prefix is "fl"
        String[] words1 = { "flower", "flow", "flight" };
        System.out.println("Output 1: " + longestCommonPrefix(words1)); // Output: fl

        // Test Case 2: No common prefix
        String[] words2 = { "dog", "racecar", "car" };
        System.out.println("Output 2: " + longestCommonPrefix(words2)); // Output: ""
    }

}
