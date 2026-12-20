
public class Searchinsertposition1 {


    static class Solution {
        public int searchInsert(int[] nums, int target) {
            int count = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == target) {
                    return i;
                }
                if (nums[i] < target) {
                    count++;
                }
            }
            return count;
        }
    }


    public static void main(String[] args) {
        Solution solution = new Solution();


        int[] nums1 = { 1, 3, 5, 6 };
        int target1 = 5;
        System.out.println("Output 1: " + solution.searchInsert(nums1, target1)); // Expected: 2


        int[] nums2 = { 1, 3, 5, 6 };
        int target2 = 2;
        System.out.println("Output 2: " + solution.searchInsert(nums2, target2)); // Expected: 1


        int[] nums3 = { 1, 3, 5, 6 };
        int target3 = 7;
        System.out.println("Output 3: " + solution.searchInsert(nums3, target3)); // Expected: 4
    }

}
