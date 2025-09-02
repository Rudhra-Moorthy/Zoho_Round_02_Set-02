package round2questions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/*
Given a String, print the character whose count is Odd, maintain the original order
str: "aabbccdce"
output: "cde"

 */

public class OddCharCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(findOddCount(s));
        sc.close();
    }

    private static String findOddCount(String s) {
        Map<Character, Integer> frequency = new LinkedHashMap<>();
        StringBuilder result = new StringBuilder();
        for(char ch: s.toCharArray()) {
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }
        for(char ch: frequency.keySet()) {
            if(frequency.get(ch) % 2 != 0) {
                result.append(ch);
            }
        }
        return result.toString();
    }
}