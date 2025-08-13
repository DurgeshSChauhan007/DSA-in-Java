import java.util.Scanner;

public class StringCaseChange {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String1: ");
        String name = sc.nextLine();

        System.out.println("String1 " + name);

        System.out.println("String1 in Uppercase: " + name.toUpperCase());
        System.out.println("String1 in Lowercase: " + name.toLowerCase());
    }
}
