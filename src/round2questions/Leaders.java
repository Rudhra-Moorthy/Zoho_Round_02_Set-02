package round2questions;

/*  -> Leaders in an array, Array is given, Should print the leader
 that should greater among the elements on the right side
 */

/*  Input -> arr = {16, 17, 4, 3, 5, 2}
    Output -> 17 5 2
 */

public class Leaders {

    public static void main(String[] args) {

        int[] arr = {16, 17, 4, 3, 5, 2};
        int max = Integer.MIN_VALUE;
        StringBuilder result = new StringBuilder();
        for (int i = arr.length - 1; i >= 0; i--) {
            if(max < arr[i]) {
                max = arr[i];
                result.insert (0, max + " ");
            }
        }
        System.out.println(result);

    }

}
