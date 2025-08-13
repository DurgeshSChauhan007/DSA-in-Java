import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class SortingLists {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in array: ");
        int n = sc.nextInt();

        List<Integer> number = new ArrayList<>();

        System.out.println("Enter the elements in array: ");
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + (i + 1) + " element: ");
            number.add(sc.nextInt());
        }

        Collections.sort(number);

        System.out.println("Sorted array: " + number);

        // Time complexity: O(n*log(n*k))
        // Space complexity: O(n)

        sc.close();


    }
}
