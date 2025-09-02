package Pattern_Printing;

public class PythonPattern {

    public static void main(String[] args) {
        String word = "Python";

        // first half: increasing pattern
        for(int i = 1; i <= word.length(); i++) {
            System.out.println(word.substring(0, i));
        }

        // Second half: decreasing pattern
        for (int i = word.length() - 1; i >= 1; i--){
            System.out.println(word.substring(0, i));
        }

    }
}
