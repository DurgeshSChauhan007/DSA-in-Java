import java.util.Scanner;

public class matrixTranspose {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of Matrix: ");

        int n = sc.nextInt();

        int[][] matrix = new int[n][n];
        int[][] matrixT = new int[n][n];

        System.out.println("Matrix A: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Transpose of Matrix A: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrixT[i][j] = matrix[j][i];
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrixT[i][j] + " ");
            }
            System.out.println();
        }
    }
}
