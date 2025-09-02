package round2questions.UniqueElements;

import java.util.HashMap;
import java.util.Map;

/* Time complexity -> O(N)
   Space complexity -> O(N)
 */

public class HashMapApproach {

    public static void main(String[] args) {
        int[] arr = {4,5,3,4,5,3};
        System.out.println(findUniqueElement(arr));
    }

    private static int findUniqueElement(int[] arr) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int n: arr){
            frequency.put(n, frequency.getOrDefault(n, 0) + 1);
        }
        for (int n: arr){
            if(frequency.get(n) == 1) {
                return n;
            }
        }
        return -1;
    }


}
