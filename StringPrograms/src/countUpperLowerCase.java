import java.util.Scanner;

public class countUpperLowerCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        int lower = 0, upper = 0;

        for (char ch : str.toCharArray()) {
            if (Character.isUpperCase(ch)) upper++;
            else if (Character.isLowerCase(ch)) lower++;
        }

        System.out.println("Number of Uppercase Letter: " + upper);
        System.out.println("Number of Lowercase Letter: " + lower);
    }
}
