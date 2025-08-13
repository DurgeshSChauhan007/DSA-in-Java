import java.util.Scanner;

public class charAt {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");

        String name = sc.nextLine();
        System.out.println("Enter the Index: ");
        int i = sc.nextInt();

        System.out.println("Character at index " + i  + ": " + name.charAt(i));

    }
}
