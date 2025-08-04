public class Patterns {
    // Prints a left-aligned triangle of stars
    // *
    // * *
    // * * *
    // ...
    static void pattern2(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // Prints a left-aligned triangle of increasing numbers per row
    // 1
    // 12
    // 123
    // ...
    static void pattern3(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Prints a left-aligned triangle with each row filled with its row number
    // 1
    // 22
    // 333
    // ...
    static void pattern4(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    // Prints an inverted left-aligned triangle of stars
    // * * * *
    // * * *
    // * *
    // *
    static void pattern5(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=n-i+1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // Prints an inverted left-aligned triangle of numbers
    // 1234
    // 123
    // 12
    // 1
    static void pattern6(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=n-i+1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Prints a centered pyramid of stars
    //    *
    //   ***
    //  *****
    // .....
    static void pattern7(int n) {
        for (int i=1; i<=n; i++) {
            // Print leading spaces
            for (int j = 1; j<=n-i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int k = 1; k<=(2*i)-1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Prints an inverted centered pyramid of stars
    // *******
    //  *****
    //   ***
    //    *
    static void pattern8(int n) {
        for (int i=0; i<=n-1; i++) {
            // Print leading spaces
            for (int j = 0; j<=i-1; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int k = 0; k<2*n - (2*i + 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    //=====================Check this specific pattern========================
    // Prints a diamond shape of stars
    // *
    // * *
    // * * *
    // * *
    // *
    static void pattern10(int n) {
        for (int i=1; i<=2*n - 1; i++) {
            int stars = i;
            if (i>n) stars = 2*n - i;
            // Print stars
            for (int j = 1; j<=stars; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // Prints a triangle of alternating 1s and 0s, starting with 1 on odd rows and 0 on even rows
    // 1
    // 01
    // 101
    // 0101
    static void pattern11(int n) {
        int start = 1;
        for (int i=1; i<=n; i++) {
            if (i%2!=0) start = 1;
            else start = 0;
            for (int j = 1; j <= i; j++) {
                System.out.print(start);
                start = 1 - start;            
            }
            System.out.println();
        }
    }

    // Prints a pattern with numbers increasing and then decreasing, separated by spaces
    // 1      1
    // 12    21
    // 123  321
    // 12344321
    static void pattern12(int n) {
        for (int i=1; i<=n; i++) {
            // Print increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            // Print spaces
            for (int k = 1; k <= (2*n)-(2*i); k++) {
                System.out.print(" ");
            }
            // Print decreasing numbers
            for (int l = i; l >= 1; l--) {
                System.out.print(l);
            }
            System.out.println();
        }
    }

    // Prints a triangle with consecutive numbers
    // 1
    // 2 3
    // 4 5 6
    // ...
    static void pattern13(int n) {
        int count = 1;
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print(count+" ");
                count++;
            }
            System.out.println();
        }
    }

    // Prints a triangle of increasing alphabets per row
    // A
    // AB
    // ABC
    // ...
    static void pattern14(int n) {
        for (int i=1; i<=n; i++) {
            for (char j = 'A'; j<'A'+i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Prints an inverted triangle of alphabets
    // ABCDE
    // ABCD
    // ABC
    // AB
    // A
    static void pattern15(int n) {
        for (int i=1; i<=n; i++) {
            for (char j = 'A'; j<'A'+n-i+1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Prints a triangle where each row contains the same alphabet, increasing each row
    // A
    // BB
    // CCC
    // DDDD
    // ...
    static void pattern16(int n) {
        char ch='A';
        for (int i=1; i<=n; i++) {
            for (char j = 1; j<=i; j++) {
                System.out.print(ch);
            }
            System.out.println();
            ch++;
        }
    }

    /* =========================== Faced problem with this pattern ==========================
    Prints a centered pyramid with increasing and then decreasing alphabets
        A
       ABA
      ABCBA
     ABCDCBA
    ABCDEDCBA
    */
    static void pattern17(int n) {
        for (int i=1; i<=n; i++) {
            // Print leading spaces
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }
            char ch = 'A';
            int breakpoint = (2*i - 1)/2;
            // Print increasing then decreasing alphabets
            for (int k = 1; k <= 2*i - 1; k++) {
                System.out.print(ch);
                if (k<=breakpoint) ch++;
                else ch--;
            }
            System.out.println();
        }
    }

    // Prints a triangle of alphabets starting from the rightmost character
    // E
    // DE
    // CDE
    // BCDE
    // ABCDE
    static void pattern18(int n) {
        char cj = (char) ('A' + n - 1);
        for (int i=1; i<=n; i++) {
            for (char ch = (char) (cj - i + 1); ch <= cj; ch++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }

    /*
    Prints a pattern with two mirrored triangles of stars separated by spaces
    ********
    ***  ***
    **    **
    *      *
    *      *
    **    **
    ***  ***
    ********
    */
    static void pattern19(int n) {
        // Upper part
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=n-i+1; j++) {
                System.out.print("*");
            }
            for (int k = 1; k <= 2*(i-1); k++) {
                System.out.print(" ");
            }
            for (int j = 1; j<=n-i+1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // Lower part
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print("*");
            }
            for (int k = 1; k <= 2*(n-i); k++) {
                System.out.print(" ");
            }
            for (int j = 1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
    Prints a pattern with two mirrored triangles of stars separated by spaces (inverted)
    *      *
    **    **
    ***  ***
    ********
    ***  ***
    **    **
    *      *
    */
    static void pattern20(int n) {
        // Upper part
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print("*");
            }
            for (int k = 1; k <= (n-i)*2; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // Lower part
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=n-i; j++) {
                System.out.print("*");
            }
            for (int k = 1; k <= i*2; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j<=n-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Prints a square with stars on the border and spaces inside
    // *****
    // *   *
    // *   *
    // *   *
    // *****
    static void pattern21(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j <=n ; j++) {
                if (i==1 || i==n || j==1 || j==n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern21(5);
    }
}
