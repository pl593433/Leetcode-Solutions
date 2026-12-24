
import java.util.Arrays;
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }
}

public class mergesortedarray {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // Example test case
        // nums1 has extra space (0s) at the end to hold elements from nums2
        int[] nums1 = { 1, 2, 3, 0, 0, 0 };
        int m = 3;
        int[] nums2 = { 2, 5, 6 };
        int n = 3;

        // Call the merge method
        solution.merge(nums1, m, nums2, n);

        // Print the merged array
        System.out.println("Merged Array: " + Arrays.toString(nums1));
    }
}

