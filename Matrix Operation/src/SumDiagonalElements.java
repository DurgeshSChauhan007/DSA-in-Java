import java.util.Scanner;

public class SumDiagonalElements {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of matrix: ");

        int n = sc.nextInt();

        System.out.println("Enter the elements of Matrix: ");
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Sum of diagonal elements
        int sum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    sum += matrix[i][j];
                }
            }
        }

        System.out.println(sum);
    }
}
