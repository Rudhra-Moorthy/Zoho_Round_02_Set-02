package round2questions;

import java.util.Scanner;

public class AddOneDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(AddOneDigit(num));
        sc.close();
    }

    public static int AddOneDigit(int num) {
        if(num == 0){
            return 0;
        }
        if(num % 9 == 0) {
            return 9;
        }
        return num % 9;
    }
}
