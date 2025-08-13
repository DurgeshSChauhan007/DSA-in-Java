import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        String result = "";

        for (char ch : str.toCharArray()) {
            char c = ch;
            if (result.indexOf(c) == -1) {
                result += c;
            }
        }
        System.out.println("Without Duplicate: " + result);

    }
}
