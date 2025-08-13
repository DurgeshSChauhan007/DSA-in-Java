import java.util.Scanner;

public class SumOfArray {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in array: ");
        int n = sc.nextInt();

        int[] array = new int[n];
        System.out.println("Enter the elements of array: ");

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += array[i];
        }

        System.out.println("Sum of array is: " + sum);
    }
}
