import java.util.Arrays;
import java.util.Scanner;

public class CountingSort {
    public static void CountingSort(int[] arr) {
        if (arr.length == 0) return;

        // find max value
        int max = arr[0];
        for(int num : arr) {
            if (num > max)
                max = num;
        }

        // Step1: Count array
        int[] count = new int[max + 1];
        for(int num : arr) {
            count[num]++;
        }

        // Step2: Cumulative Count
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }

        // Step3: Output array (Stable Sorting)
        int[] output = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i]] - 1] = arr[i];
            count[arr[i]]--;
        }

        // Step4: Copy back
        System.arraycopy(output, 0, arr, 0, arr.length);
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number elements of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Time Complexity: Best Case: O(n + k), Average Case: O(n + k), Worst Case: O(n + k)
        // Space Complexity: O(n + k)
        // Stable: Yes
        // In place: No

        CountingSort(arr);

        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
