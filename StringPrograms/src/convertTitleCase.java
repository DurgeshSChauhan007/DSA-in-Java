import java.util.Scanner;

public class convertTitleCase {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        String[] words = str.toLowerCase().split(" ");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
                result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
        }
        System.out.println("Title Case: " + result.toString().trim());
    }
}
