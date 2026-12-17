import java.util.Scanner;

public class Reverse {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int num = sc.nextInt();

        int ans = 0;
        while(num > 0){
            int rem = num%10;
            num /= 10;
            ans = ans*10+rem;
        }
        System.out.println("The Reversed Number is : "+ans);
    }
}
