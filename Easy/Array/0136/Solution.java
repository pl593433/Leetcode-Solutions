public class Solution {

  
    public int singleNumber(int[] nums) {
        // Initialize result to 0. 
        // Any number XORed with 0 returns the number itself (a ^ 0 = a).
        int result = 0;

        // Iterate through each number in the array
        for (int num : nums) {
            // Apply the bitwise XOR (^) operator.
            // Duplicate numbers cancel each other out because (a ^ a = 0).
            result = result ^ num;
        }

        // After all duplicate pairs cancel out to 0, only the unique number remains.
        return result;
    }

   
    public static void main(String[] args) {
        Solution solution = new Solution();

        
        int[] nums = {4, 1, 2, 1, 2};

        // Call the method and store the result
        int uniqueNumber = solution.singleNumber(nums);

        // Print the output (Expected: 4)
        System.out.println("The single number is: " + uniqueNumber);
    }
}
