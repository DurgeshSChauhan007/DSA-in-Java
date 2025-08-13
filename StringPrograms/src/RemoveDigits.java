import java.util.Scanner;

public class RemoveDigits {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        String str1 = str.replaceAll("\\d", "");
        System.out.println("String without removing digits: " + str1);

    }
}
