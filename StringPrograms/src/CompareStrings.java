import java.util.Scanner;

public class CompareStrings {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String1: ");
        String name1 = sc.nextLine();

        System.out.println("Enter the String2: ");
        String name2 = sc.nextLine();

        System.out.println("Enter the String3: ");
        String name3 = sc.nextLine();

        // Compare the strings with different functions
        System.out.println(name1.equals(name2));
        System.out.println(name1.equals(name3));
        System.out.println(name1.equalsIgnoreCase(name3));
    }
}
