package round2questions;

public class FindArrayMaxNumber {

    public static void main(String[] args) {
        int[] arr = {8,9,7,1,1};
        int[] count = new int[10];
        for (int n: arr){
            count[n]++;
        }
        StringBuilder result = new StringBuilder();
        for (int i = 9; i >= 0 ; i--) {
            while(count[i] > 0){
                result.append(i);
                count[i]--;
            }
        }
        System.out.println(result);
    }

}
