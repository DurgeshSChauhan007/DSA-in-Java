import java.util.Scanner;

public class containsOnlyDigit {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        boolean onlyDigit = str.matches("\\d+");
        System.out.println("Contains only digits: " + onlyDigit);
    }
}
