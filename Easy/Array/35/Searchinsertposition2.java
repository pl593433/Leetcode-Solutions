
class Solution {
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
}






public class Searchinsertposition2 {

    public static void main(String[] args) {
        Solution sol = new Solution();
        
        int[] nums = {1, 3, 5, 6};
        
        System.out.println("Target 5 -> Index: " + sol.searchInsert(nums, 5)); // Output: 2
        System.out.println("Target 2 -> Index: " + sol.searchInsert(nums, 2)); // Output: 1
        System.out.println("Target 7 -> Index: " + sol.searchInsert(nums, 7)); // Output: 4
        System.out.println("Target 0 -> Index: " + sol.searchInsert(nums, 0)); // Output: 0
    }
}

