import java.util.Scanner;

public class ReverseManually {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        int len = str.length();
        String reversed = "";

        for (int i = len - 1; i >= 0; --i) {
            reversed += str.charAt(i);
        }

        System.out.println("Reversed: " + reversed);


    }
}
