public class Shadowing {
    static int x = 100;
    // This will be shadowed at line 8
    static void main() {
        System.out.println(x); //100
        int x = 40;
        System.out.println(x); //40
        fun();

    }

static void fun(){
    System.out.println(x);
}}