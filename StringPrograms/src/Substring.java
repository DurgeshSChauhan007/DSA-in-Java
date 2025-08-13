import java.util.Scanner;

public class Substring {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");

        String name = sc.nextLine();
        System.out.println("String from index 6: " + name.substring(6));
        System.out.println("String from 0 to 3: " + name.substring(0, 3));
    }
}
