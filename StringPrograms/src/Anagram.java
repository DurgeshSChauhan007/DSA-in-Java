import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String1: ");
        String string1 = sc.nextLine();
        System.out.println("Enter the String2: ");
        String string2 = sc.nextLine();

        char[] a1 = string1.toCharArray();
        char[] a2 = string2.toCharArray();

        Arrays.sort(a1);
        Arrays.sort(a2);

        if (Arrays.equals(a1, a2)) {
            System.out.println("Strings are anagrams.");
        }
        else {
            System.out.println("Strings are not anagrams.");
        }


    }
}
