import java.util.Scanner;

public class CountAlphaDIgitSpecial {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:  ");
        String str = sc.nextLine();
        int alphabet = 0, digit = 0, special = 0;

        for (char ch : str.toCharArray()){
            if (Character.isLetter(ch)) {
                alphabet++;
            }
            else if (Character.isDigit(ch)) {
                digit++;
            }
            else {
                special++;
            }
        }
        System.out.println("Number Of Alphabets: " + alphabet);
        System.out.println("Number Of Digits: " + digit);
        System.out.println("Number Of special characters: " + special);
    }
}
