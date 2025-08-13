import java.util.Scanner;

public class LongestWords {
    public  static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String sentence = sc.nextLine();

        String[] str = sentence.split(" ");
        String longest = "";

        for (String word : str) {
            if (longest.length() < word.length()) {
                longest = word;
            }
        }

        System.out.println("Longest Word is: " + longest);
    }
}
