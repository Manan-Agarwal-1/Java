import java.util.Scanner;
public class Calculator {
    static void main() {
        Scanner in = new Scanner(System.in);
        //Take input from user unti X or x
        int ans = 0;
        while(true){
            System.out.println("Enter Operator ");
            char op = in.next().trim().charAt(0);
            if(op == '+' ||op == '-' || op == '*' || op == '/' || op == '%'){
                //input 2 numbers
                System.out.println("Enter Numbers : ");
                int num1 = in.nextInt();
                int num2 = in.nextInt();
                if (op == '+'){
                    ans = num1 + num2;
                }
                if(op == '-'){
                    ans = num1-num2;
                }
                if(op == '*'){
                    ans = num1*num2;
                }
                if(op == '/'){
                    if(num2 != 0){
                        ans = num1/num2;
                    }
                }
                if(op == '%'){
                    ans = num1%num2;
                }
            } else if (op == 'x' || op == 'X') {
                break;
            }
            else{
                System.out.println("Invalid operation");
            }
            System.out.println(ans);
        }
    }

}
