import java.util.Scanner;

public class Count_Num {
    static void main() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int n = in.nextInt();
        System.out.println("Enter number to find : ");
        int i = in.nextInt();

        int count = 0;
        while(n > 0){
            int rem = n%10;
            if(rem == i){
                count ++;
            }
            n /= 10;
        }
        System.out.println("The Number appeared : "+count);
    }
}
