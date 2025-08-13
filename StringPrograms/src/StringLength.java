import java.util.Scanner;

public class StringLength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String Name: ");
        String Name = sc.nextLine();

        // String length using loops
        int length = 0;
        for (char s : Name.toCharArray()) {
            length++;
        }

        System.out.println("Length of String: " + length);

        // String length using functions
        System.out.println("Length of String: " +  Name.length());

    }
}
