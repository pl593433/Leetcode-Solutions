
import java.util.Arrays;

public class twosum2 {

    public static  int []solution(int []nums,int target){
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if (nums[i]+nums[j]== target) {
                    return new int[]{i,j};
                }
            }
        }
          return new int[]{};
    }
    public static void main(String[] args) {
        int arr[]={2,7,8,5,6};
        int target = 9;

        int []res = solution(arr,target);
        System.out.println(Arrays.toString(res));
    }
}
