import java.math.BigInteger;
import java.util.Scanner;
public class Basic_4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number 1 : ");
        int a = sc.nextInt();
        System.out.println("Enter number 2 : ");
        int b = sc.nextInt();
        int c = a + b;
        System.out.println("The sum is " + c);
        BigInteger bg = sc.nextBigInteger();
        System.out.println("The sum is " + bg);
        boolean flag = sc.nextBoolean();
        System.out.println("The sum is " + flag);
        short sh = sc.nextShort();
        System.out.println("The sum is " + sh);
        float f = sc.nextFloat();
        System.out.println("The sum is " + f);
        sc.close();
    }
}

