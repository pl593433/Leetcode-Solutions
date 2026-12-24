import java.util.*;
public class removedupplicatefromsortedarray {
    public static int removeDuplicates(int[] nums) {
        // Edge case: if the array is empty, there are 0 unique elements
        if (nums.length == 0) {
            return 0;
        }

        // 'k' tracks the index where the next unique element should be placed.
        // Start at 1 because the first element (index 0) is always unique.
        int k = 1;

        // Iterate through the array starting from the second element
        for (int i = 1; i < nums.length; i++) {
            // Compare the current element with the previous element.
            // Since the array is sorted, a difference means we found a new unique value.
            if (nums[i] != nums[i - 1]) {
                // Place the new unique element at index 'k'
                nums[k] = nums[i];
                // Move 'k' forward to the next available slot
                k++;
            }
        }

        // Return the total count of unique elements
        return k;
    }

    public static void main(String[] args) {
        // Sample sorted input array with duplicates
        int[] nums = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };

        // Call the function and store the count of unique elements
        int k = removeDuplicates(nums);

        // Print the results
        System.out.println("Number of unique elements (k): " + k);

        System.out.print("Modified array (first k elements): ");
        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }

        System.out.println("\nFull underlying array: " + Arrays.toString(nums));
    }

}
