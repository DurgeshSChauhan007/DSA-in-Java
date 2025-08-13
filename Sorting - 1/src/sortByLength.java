import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class sortByLength {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in array: ");
        int n = sc.nextInt();
        sc.nextLine();

        List<String> array = new ArrayList<>();

        System.out.println("Enter the elements in array: ");
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + (i + 1) + " element: ");
            array.add(sc.nextLine());
        }

        Collections.sort(array, (a, b) -> a.length() - b.length());

        System.out.println("Sort by length(short length first): " + array);

        // Time Complexity: O(n*logn)
        // Space Complexity: O(n)

        Collections.sort(array, (a, b) -> b.length() - a.length());

        System.out.println("Sort by length(large length first): " + array);
    }
}
