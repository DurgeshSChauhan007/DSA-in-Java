import java.util.Scanner;

public class IntersectionOfArray {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in array1: ");
        int m = sc.nextInt();

        int[] array1 = new int[m];
        System.out.println("Enter the elements of array1 in sorted order: ");

        for (int i = 0; i < m; i++) {
            array1[i] = sc.nextInt();
        }

        System.out.println("Enter the number of elements in array2: ");
        int n = sc.nextInt();

        int[] array2 = new int[n];
        System.out.println("Enter the elements of array2 in sorted order: ");

        for (int i = 0; i < n; i++) {
            array2[i] = sc.nextInt();
        }

        int i = 0, j = 0;
        System.out.println("Intersection of arrays (without duplicates):");
        while (i < m && j < n) {
            if (i > 0 && array1[i] == array1[i - 1]) {
                i++;
                continue;
            }
            if (j > 0 && array2[j] == array2[j - 1]) {
                j++;
                continue;
            }

            if (array1[i] > array2[j]) {
                j++;
            }
            else if (array1[i] < array2[j]) {
                i++;
            }
            else {
                System.out.print(array1[i] + " ");
                i++;
                j++;
            }
        }
        sc.close();
    }
}
