import java.util.Scanner;

public class CountOccurenceOfSpecificChar {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        System.out.println("Enter the target character: ");
        char target = sc.next().charAt(0);
        int count = 0;

        for (char ch : str.toCharArray()) {
            if (ch == target) count++;
        }

        System.out.println("The occurence of " + target + " is: " + count);
    }
}
