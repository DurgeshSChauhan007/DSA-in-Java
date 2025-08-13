import java.util.Scanner;

public class replaceCharacter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String name = sc.nextLine();

        System.out.println("replace character a with o: " + name.replace('a', 'o'));

    }
}
