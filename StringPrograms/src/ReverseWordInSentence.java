import java.util.Scanner;

public class ReverseWordInSentence {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word: words) {
            result.append(new StringBuilder(word).reverse().toString()).append(" ");
        }

        System.out.println("Reversed Words: " + result.toString().trim());
    }
}
