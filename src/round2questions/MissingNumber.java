package round2questions;

public class MissingNumber {

    public static void main(String[] args) {
        int[] arr = {3,2,1,4,5};   // -> Missing number: 0
        System.out.println(findMissingNumber(arr));
    }

    private static int findMissingNumber(int[] arr) {
        int length = arr.length;
        int total = length * (length + 1) / 2;
        for (int num: arr){
            total -= num;
        }
        return total;
    }

}
