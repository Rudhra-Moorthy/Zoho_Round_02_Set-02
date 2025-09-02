package round2questions;

/*  Time complexity -> O(n)
    Space complexity -> O(1)
 */

public class Equilibrium_Index {

    public static void main(String[] args) {
        int[] arr = {3,4,5,1,13,12,1};           // 3,4,5,1,13,12,1 -> 3,4,9,6,1
        System.out.println(equilibriumIndex(arr));
    }

    private static int equilibriumIndex(int[] arr) {

        int totalSum = 0;
        int leftSum = 0;
        for (int i: arr) {
            totalSum += i;
        }

        for (int i = 0; i < arr.length ;i++){
            totalSum -= arr[i];
            if(totalSum == leftSum){
                return i;
            }
            leftSum += arr[i];
        }

        return -1;

    }

}
