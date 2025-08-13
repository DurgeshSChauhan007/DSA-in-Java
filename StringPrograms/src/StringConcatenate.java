import java.util.Scanner;

public class StringConcatenate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String1: ");
        String Name1 = sc.nextLine();
        System.out.println("Enter the String2: ");
        String Name2 = sc.nextLine();

        String Concatenate = Name1 + " " +  Name2;
        System.out.println("String after concatenation: " + Concatenate);

    }
}
