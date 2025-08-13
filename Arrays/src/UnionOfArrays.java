import java.util.Scanner;

public class UnionOfArrays {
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
        while(i < m && j < n) {
            while(i > 0 && i < m && array1[i] == array1[i - 1]) i++;
            while (j > 0 && j < n && array2[j] == array2[j - 1]) j++;

            if (i >= m || j >= n) break;

            if (array1[i] < array2[j]) {
                System.out.print(array1[i++] + " ");
            }
            else if (array1[i] > array2[j]) {
                System.out.print(array2[j++] + " ");
            }
            else {
                System.out.print(array1[i] + " ");
                i++;
                j++;
            }
        }

        while (i < m) {
            if (i == 0 || array1[i] != array1[i - 1]){
                System.out.print(array1[i] + " ");
            }
            i++;
        }

        while (j < n) {
            if (j == 0 || array2[j] != array2[j - 1]){
                System.out.print(array2[j] + " ");
            }
            j++;
        }
        sc.close();
    }
}
