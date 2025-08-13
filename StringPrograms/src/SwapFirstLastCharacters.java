import java.util.Scanner;

public class SwapFirstLastCharacters {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        if (str.length() <= 1) {
            System.out.println(str);
        }

        char first = str.charAt(0);
        char last = str.charAt(str.length() - 1);
        String mid = str.substring(1, str.length() - 1);

        System.out.println("New String: " + last + mid + first);
    }
}
