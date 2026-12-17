import java.util.Arrays;

public class VarArgs {
    static void main() {
        fun(2,3,4,2,4,5,5,8);
    }

    static void fun(int ...v) {
        System.out.println(Arrays.toString(v));
    }
}
