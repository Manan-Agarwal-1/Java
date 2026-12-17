public class Basic_2 {
    static void main() {
        //Numeric DT - short , byte , int , long
        byte num1 = 127; //Its range is from -128 to 127
        System.out.println("num1 = " + num1);
        short num2 = 32767;
        System.out.println("num2 = " + num2);
        int num3 = 5000;
        System.out.println("num3 = " + num3);
        long num4 = 9223372036854775807L;
        System.out.println("num4 = " + num4);
        //Floating DT
        float num5 = 3.14f;
        System.out.println("num5 = " + num5);
        double num6 = 3.144646464;
        System.out.println("num6 = " + num6);
        char num7 = 'a';
        System.out.println("num7 = " + num7);
        boolean num8 = true;
        System.out.println("num8 = " + num8);
        // ASCII Value Concept
        //This is also a tyoe of Explicit Typecasting
        char num9 = 'a';
        System.out.println("num9 = " +(char)(num9+2));
        char num10 = 'a';
        System.out.println("num10 = " +(num10+2));

    }
}
