package Pattern_Printing;

import java.util.Scanner;

// Diamond pattern printing

public class StarTriangle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Upper half
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 2 * n - 1; j++) {
                if (i + j <= n || j - i >= n) {
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }

        // Lower half
        for(int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= 2 * n - 1; j++){
                if(i + j <= n || j - i >= n) {
                    System.out.print("  ");
                }else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
        sc.close();

    }

}
