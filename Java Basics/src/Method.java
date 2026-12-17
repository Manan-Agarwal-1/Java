public class Method {
    //Method Decelaration/Definition
    static void print_table(){
        for(int j=1;j<=10;j++){
            System.out.println(2*j);
        }
    }
    static void main(){
        System.out.println("Hello World");
        //Invoke and Call Methods
        print_table();
        print_sum(11,11);
        System.out.println("Hello");
        multiply(12,2);
        int result = add(55,25);
        System.out.println("Result: "+result);
        System.out.println(add(5,7));
        System.out.println(add(5,7,9));
        int num = 5;
        System.out.println("inside main : "+num);
        solve(num);
        System.out.println("inside num : "+num);
    }
    static void print_sum(int a, int b){
        int sum = a+b;
        System.out.println(sum);
    }
   static void multiply(int a, int b){
        int mul = a*b;
        //if we go for return here then sout will not be executed and it will give us an error
        System.out.println(mul);
        //return
        //here return doesnt play a role its not necessary
        //simply it doesn't make any sense over here
    }
    static int add(int a, int b) {
        int sum = a + b;
        return sum;
    }
        //Methods Overloading
        static int add(int a, int b, int c){
            return a+b+c;
        }
        //Call By Value
    static void solve(int num){
        System.out.println("inside solve : "+num);
        num = num * 10;
        System.out.println("inside solve : "+num);
    }
    static void print_multiple(){
        int value = 20;
        for (int i=1; i<=10; i++){
            System.out.println(20*i);
        }
    }
    }
