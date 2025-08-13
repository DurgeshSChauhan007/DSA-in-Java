import java.util.Scanner;

public class IdentityMatrix {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of Matrix: ");
        int n = sc.nextInt();

        System.out.println("Enter the Matrix: ");
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int flag = 1;

        // Check if the matrix is identity or not
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    if (matrix[i][j] != 1) {
                        flag = 0;
                        break;
                    }
                }
                else {
                    if (matrix[i][j] != 0) {
                        flag = 0;
                        break;
                    }
                }
            }
        }

        if (flag == 1) {
            System.out.println("Matrix is identity matrix.");
        }
        else {
            System.out.println("Matrix is not identity matrix.");
        }
    }
}
