import java.util.Scanner;

public class Armstrong_Num {
    static void main() {
        System.out.println("Enter the number : ");
        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        System.out.println(isArmstrong(n));
        for (int i = 0; i<1000; i++){
            if(isArmstrong(i)){
                System.out.print(i + " ");
            }
        }
    }
    static boolean isArmstrong(int n) {
        int sum = 0;
        int original = n;
        while (n>0){
            int rem = n%10;
            n = n/10;
            sum = sum +rem*rem*rem;
        }
        if(sum==original){
            return true;
        }
        else{
            return false;
        }
    }
}
