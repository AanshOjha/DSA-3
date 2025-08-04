public class Patterns {
    static void pattern2(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern3(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    static void pattern4(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    static void pattern5(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=n-i+1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern6(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j<=n-i+1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    static void pattern7(int n) {
        for (int i=1; i<=n; i++) {
            // trailing spaces
            for (int j = 1; j<=n-i; j++) {
                System.out.print(" ");
            }

            // stars 
            for (int k = 1; k<=(2*i)-1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

        static void pattern8(int n) {
        for (int i=0; i<=n-1; i++) {
            // trailing spaces
            for (int j = 0; j<=i-1; j++) {
                System.out.print(" ");
            }

            // stars 
            for (int k = 0; k<2*n - (2*i + 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
///////////////////////////////////////////////////////////////////////////
    static void pattern10(int n) {
        for (int i=1; i<=2*n - 1; i++) {
            int stars = i;
            if (i>n) stars = 2*n - i;
            // increasing stars
            for (int j = 1; j<=stars; j++) {
                System.out.print("* ");

            }
            System.out.println();

        }
    }

 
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

    static void pattern12(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            //spaces
            for (int k = 1; k <= (2*n)-(2*i); k++) {
                System.out.print(" ");
                
            }

            for (int l = i; l >= 1; l--) {
                System.out.print(l);

            }
            System.out.println();
        }
    }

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

    static void pattern14(int n) {
        for (int i=1; i<=n; i++) {
            for (char j = 'A'; j<'A'+i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    static void pattern15(int n) {
        for (int i=1; i<=n; i++) {
            for (char j = 'A'; j<'A'+n-i+1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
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

    // Faced problem ==========================================
    /*
        A
       ABA
      ABCBA
     ABCDCBA
    ABCDEDCBA
     */
    static void pattern17(int n) {
        for (int i=1; i<=n; i++) {
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");

            }
            char ch = 'A';
            int breakpoint = (2*i - 1)/2;
            for (int k = 1; k <= 2*i - 1; k++) {
                System.out.print(ch);
                if (k<=breakpoint) ch++;
                else ch--;
            }
            System.out.println();
        }
    }

    static void pattern18(int n) {
        char cj = (char) ('A' + n - 1);
        for (int i=1; i<=n; i++) {
            
            for (char ch = (char) (cj - i + 1); ch <= cj; ch++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }

    static void pattern19(int n) {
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

    static void pattern20(int n) {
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

    // Boundaries ========================================================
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
