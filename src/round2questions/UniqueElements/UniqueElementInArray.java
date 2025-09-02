package round2questions.UniqueElements;

import java.util.Scanner;

/* Time Complexity -> O(N)
   Space complexity -> O(1)
 */

public class UniqueElementInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {-6,4,4,2,5,2,5};
        System.out.println(findUniqueElement(arr));
        sc.close();
    }

    private static int findUniqueElement(int[] arr) {
        int result = 0;
        for(int n: arr) {
            result ^= n;
        }
        return result;
    }
}
