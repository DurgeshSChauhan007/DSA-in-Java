import java.util.Scanner;

public class removeAllWhiteSpaces {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String sentence = sc.nextLine();

        String noSpaces = sentence.replaceAll("\\s+", "");

        System.out.println("Sentence without whiteSpaces: " + noSpaces);
    }
}
