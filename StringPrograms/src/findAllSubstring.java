import java.util.Scanner;

public class findAllSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        int len = str.length();

        System.out.println("Substrings: ");

        for (int i = 0; i < len; i++) {
            for (int j = i; j <= len; j++) {
                System.out.println(str.substring(i, j));
            }
        }
    }
}
