
import java.util.Arrays;

public class removeelement2 {

    public int removeElement(int[] nums, int val) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[count] = nums[i];
                count++;
            }
        }
        return count;
    }


    public static void main(String[] args) {
        removeelement2 sol = new removeelement2();
        int[] nums = { 0, 1, 2, 2, 3, 0, 4, 2 };
        int val = 2;

        int k = sol.removeElement(nums, val);

        System.out.println("Count (k): " + k);
        System.out.println("Filtered array: " + Arrays.toString(Arrays.copyOf(nums, k)));
    }
}
