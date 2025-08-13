import java.util.Scanner;

public class StringToCharArray {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String str = sc.nextLine();

        char[] chars = str.toCharArray();
        for(char ch : chars) {
            System.out.print(ch + " ");
        }
    }
}
