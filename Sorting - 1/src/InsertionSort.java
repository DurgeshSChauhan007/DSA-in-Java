import java.util.Arrays;
import java.util.Scanner;

public class InsertionSort {
    public static void InsertionSort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number elements of array: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        System.out.println("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        InsertionSort(array);

        System.out.println("Insertion Sort: " + Arrays.toString(array));

        // Time Complexity: Best Case: O(n), Average Case: O(n^2), Worst Case: O(n^2)
        // Space Complexity: O(1)
        // Stable: Yes
        // In place: Yes
    }
}
