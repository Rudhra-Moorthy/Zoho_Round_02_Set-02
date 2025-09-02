package round2questions;

public class FirstNonRepeatingCharacter {

    public static void main(String[] args) {
        String str = "codei_codeit#$%^^$";
        System.out.println(findFirstNonrepeatingCharacter(str));
    }

    private static Character findFirstNonrepeatingCharacter(String str) {
        int l = str.length();
        if(l == 0 || l == 1){
            return null;
        }
        int[] count = new int[256];
        for (int i = 0; i < l; i++) {
            count[str.charAt(i)]++;
        }
        for (int i = 0; i < l; i++) {
            if(count[str.charAt(i)] == 1){
                return str.charAt(i);
            }
        }
        return null;
    }

}
