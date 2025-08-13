import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort {
    public static void SelectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number elements of array: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        System.out.println("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        SelectionSort(array);

        System.out.println("Selection Sort: " + Arrays.toString(array));

        // Time Complexity: Best Case: O(n^2), Average Case: O(n^2), Worst Case: O(n^2)
        // Space Complexity: O(1)
        // Stable: No
        // In place: Yes
    }
}
