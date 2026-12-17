public class Pattern_1 {
    static void main() {
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= 4; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Right Angle Triangle");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Rhombus");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5 - row; col++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 5; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Inverted Right Angle Triangle");
        int n = 5;
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5 - row + 1; col++) {
                System.out.print("* ");
            }
            System.out.println(" ");
        }
        System.out.println("Pyramid");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n - row; col++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * row - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("Inverted Pyramid");
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= row - 1; col++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 8 - 2 * row + 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("Hollow Rectangle ");
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= 6; col++) {
                if (row == 1 || row == 4) {
                    System.out.print("* ");
                } else {
                    if (col == 1) {
                        System.out.print("* ");
                    } else if (col == 6) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
            }
            System.out.println();
        }
        System.out.println("Hollow Right Angle Triangle");
        for (int row = 1; row <= n; row++) {
            if (row == 1 || row == 2 || row == n) {
                for (int col = 1; col <= row; col++) {
                    System.out.print("* ");
                }
            } else {
                System.out.print("* ");
                for (int col = 1; col <= row - 2; col++) {
                    System.out.print(" ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Hollow Pyramid");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n - row; col++) {
                System.out.print("  ");
            }
            if (row == 1 || row == n) {
                for (int col = 1; col <= 2 * row - 1; col++) {
                    System.out.print("* ");
                }
            } else {
                System.out.print("* ");
                for (int col = 1; col <= 2 * row - 3; col++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println(" ");
        }
        System.out.println("Diamond");
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= 4 - row; col++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * row - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int row = 1; row <= 4; row++) {
            if (row == 1) {
                continue;
            }
            for (int col = 1; col <= row - 1; col++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 8 - 2 * row + 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

