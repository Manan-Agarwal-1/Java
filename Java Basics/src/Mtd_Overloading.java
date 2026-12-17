public class Mtd_Overloading {
    static void main() {
     fun(23);
     fun("Kanha");
     int ans = sum(2,3);
     System.out.println(ans);

    }
    static int sum(int a, int b) {
        int sum = a+b;
        return sum;
    }
    static void sum(int a, int b, int c) {
        int sum = a + b + c;
        System.out.println(sum);
    }
    static void fun(int a ){
        System.out.println("First One ");
        System.out.println(a);
    }
    static void fun(String name) {
        System.out.println("Second One ");
        System.out.println(name);
    }
}
