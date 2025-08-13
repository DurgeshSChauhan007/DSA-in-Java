import java.util.Scanner;

public class StringPallindrome {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Senetence: ");
        String sentence = sc.nextLine();
        sentence = sentence.replaceAll("\\s+", "").toLowerCase();

        String reversed = new StringBuilder(sentence).reverse().toString();

        if (sentence.equals(reversed)) {
            System.out.println("Pallindrome");
        }
        else {
            System.out.println("Not a Pallindrome");
        }
    }
}
