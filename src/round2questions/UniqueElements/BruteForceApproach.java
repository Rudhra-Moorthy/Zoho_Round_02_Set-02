package round2questions.UniqueElements;

/* Time complexity -> O(N^2)
   Space complexity -> O(N)
 */

public class BruteForceApproach {
    public static void main(String[] args) {
        int[] arr = {4,5,2,5,4,2,6};
        System.out.println(findUniqueElement(arr));

    }

    private static int findUniqueElement(int[] arr) {
        for (int i : arr) {
            int count = 0;
            for (int j : arr) {
                if (i == j) {
                    count++;
                }
            }
            if (count == 1) {
                return i;
            }
        }
        return -1;
    }

}
