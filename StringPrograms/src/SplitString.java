import java.util.Scanner;

public class SplitString {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String str = sc.nextLine();
        String[] string = str.split(",");
        for (String s : string) {
            System.out.print(s + " ");
        }
    }
}
