import java.util.Scanner;

public class StringEmptyBlank {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        System.out.println("Enter the String1: ");
        String str1 = sc.nextLine();

        System.out.println("str is empty: " + str.isEmpty());
        System.out.println("str is blank: " + str.isBlank());
        System.out.println("str1 is empty: " + str1.isEmpty());
        System.out.println("str1 is blank: " + str1.isBlank());
    }
}
