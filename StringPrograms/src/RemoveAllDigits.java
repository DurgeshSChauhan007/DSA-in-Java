import java.util.Scanner;

public class RemoveAllDigits {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        String result = str.replaceAll("\\d+", "");
        System.out.println("String after removing digits from Strings: " + result);
    }
}
