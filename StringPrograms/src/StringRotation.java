import java.util.Scanner;

public class StringRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String1: ");
        String str1 = sc.nextLine();
        System.out.println("Enter the String2: ");
        String str2 = sc.nextLine();

        boolean isRotation = ((str1.length() == str2.length()) && (str1 + str1).contains(str2));

        System.out.println("Is rotation: " + isRotation);
    }
}
