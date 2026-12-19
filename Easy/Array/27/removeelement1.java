    import java.util.Arrays;

    
public class removeelement1 {

    public int removeElement(int[] nums, int val) {
        // Step 1: Count elements that are not equal to val
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                count++;
            }
        }

        // Step 2: Store valid elements in expectednums
        int[] expectednums = new int[count];
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                expectednums[j] = nums[i];
                j++;
            }
        }

        // Step 3: Copy expectednums back into nums
        for (int i = 0; i < count; i++) {
            nums[i] = expectednums[i];
        }

        return count;
    }


    public static void main(String[] args) {
        removeelement1 sol = new removeelement1();
        int[] nums = { 0, 1, 2, 2, 3, 0, 4, 2 };
        int val = 2;

        int k = sol.removeElement(nums, val);

        System.out.println("Count (k): " + k);
        System.out.println("Filtered array: " + Arrays.toString(Arrays.copyOf(nums, k)));
    }

}
