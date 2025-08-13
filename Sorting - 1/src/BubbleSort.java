import java.util.Scanner;

public class BubbleSort {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array: ");
        int n = sc.nextInt();
        int comp = 0;
        int swap = 0;

        System.out.println("Enter the elements of array: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap++;
                }
                comp++;
            }
        }

        // Print the sorted array
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("Number of Comparsion: " + comp);
        System.out.println("Number of Swaps: " + swap);

        // Time Complexity: Best Case: O(n), Average Case: O(n^2), Worst Case: O(n^2)
        // Space Complexity: O(1)
        // Stable: Yes
        // In place: Yes
    }
}
