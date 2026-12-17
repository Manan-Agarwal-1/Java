//Normal For Loop
public class Loops_1 {
    static void main() {
        for (int i = 1; i <= 4; i++) {
            System.out.println("Hi");
        }
        for (int j = 1; j <= 10; j += 2) {
            System.out.println(j);
        }
        //Nested for loop
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.println("i = " + i + ", j = " + j);
            }
        }
        for (int i = 1; i <= 10; i++) {
            if (i == 4) {
                break;
            }
            System.out.println(i);
        }
        for (int i = 1; i <= 10; i++) {
            if (i == 4) {
                continue;
            }
            System.out.println(i);
        }
        //While Loop
        int i = 1;
        while (i <= 5) {
            System.out.println(i);
            i++;
        }
        //Nested While Loop
        int j = 1;
        while (j <= 1) {
            int k = 1;
            while (k <= 3) {
                System.out.println("j = " + j + " k= " + k);
                k++;
            }
            j++;
        }
        //do while loop always runs atleast once
        int l = 1;
        do {
            System.out.println(l);
            l++;
        }
        while(l<0);

    }
}