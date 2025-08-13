import java.util.Scanner;

public class ReverseArray {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in array: ");
        int n = sc.nextInt();

        int[] array = new int[n];
        System.out.println("Enter the elements of array: ");

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        // Naive approach: Print in reverse without modifying array
        System.out.println("Reversed array (naive approach):");
        for (int i = n - 1; i >= 0; --i) {
            System.out.print(array[i] + " ");
        }

        // Good approach: In-place reversal
        for (int i = 0; i < n / 2; i++) {
            int temp = array[i];
            array[i] = array[n - i - 1];
            array[n - i - 1] = temp;
        }

        // Print the array after in-place reversal
        System.out.println("\nReversed array (in-place):");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }

        sc.close();
    }
}
