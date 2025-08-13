import java.util.Scanner;

public class CheckPallindrome {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        String rev = new StringBuilder(str).reverse().toString();
        if (str.equals(rev)) {
            System.out.println(str + " is a pallindrome.");
        }
        else {
            System.out.println(str + " is not a pallindrome.");
        }
    }
}
