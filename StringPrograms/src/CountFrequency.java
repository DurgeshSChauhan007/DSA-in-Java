import java.util.HashMap;
import java.util.Scanner;

public class CountFrequency {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();

        HashMap<Character, Integer>freq = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                freq.put(ch, freq.getOrDefault(ch, 0) + 1);
            }
        }

        for (char ch : freq.keySet()) {
            System.out.println(ch + ": " + freq.get(ch));
        }
    }
}
