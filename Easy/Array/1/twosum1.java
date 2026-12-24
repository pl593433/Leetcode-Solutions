import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> find = new HashMap<>(); // create hashmap key:num, value:index
        for (int i = 0; i < nums.length; i++) { // to access each element
            int search = target - nums[i]; // calculate to reach in target
            if (find.containsKey(search)) { // check needed num already exist in map
                return new int[]{find.get(search), i}; // return index of search and current index
            }
            find.put(nums[i], i); // if not exist in map then store num and index
        }
        return new int[]{}; // return empty if not found
    }
}

public class twosum1 {
    public static void main(String[] args) {
        Solution sol = new Solution();
        
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        
        int[] result = sol.twoSum(nums, target);
        System.out.println(Arrays.toString(result));
    }
}
