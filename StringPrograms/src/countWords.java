import java.util.Scanner;

public class countWords {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");

        String sentence = sc.nextLine();
        String[] word = sentence.trim().split("\\s+");
        System.out.println("Words in sentence: " + word.length);
    }
}
