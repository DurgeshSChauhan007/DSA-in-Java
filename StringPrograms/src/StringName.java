import java.util.Scanner;

public class StringName {
    public static void main (String[] args) {

        // String declared at compile time
        String name = "Java Programming";
        System.out.println("Name: " + name);

        // String declared at runtime
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name1: ");
        String name1 = sc.nextLine();

        System.out.println("Name: " + name1);
    }
}
