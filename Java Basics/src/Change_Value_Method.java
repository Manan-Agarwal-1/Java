import java.util.Arrays;

public class Change_Value_Method {
    static void main() {
        //Create AN Array
        int[] arr = {1, 3, 2, 45, 60};
        change(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void change (int[] nums){
        nums[0] = 99;
    }
}
