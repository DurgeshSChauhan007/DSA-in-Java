import java.util.Arrays;
import java.util.Scanner;

public class SortingArrays {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in array: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        System.out.println("Enter the elements in array: ");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        // Sorting using Arrays.sort()
        Arrays.sort(array);

        // for (int i = 0; i < n; i++) {
        //    System.out.print(array[i] + " ");
        //  }

        System.out.println(Arrays.toString(array));

        // Time Complexity:  Average Case: O(n*logn), Best Case: O(n*logn), Worst Case: O(n^2)
        // Space Complexity: O(logn)

        sc.close();
    }
}
