import java.util.Scanner;

public class matrixRotation {
    static int[][] rotate90(int[][] mat) {
        int n = mat.length;
        int[][] res = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[j][n - i - 1] = mat[i][j];
            }
        }

        return res;
    }

    static int[][] rotate180(int[][] mat) {
        int n = mat.length;
        int[][] res = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[n - i - 1][n - j - 1] = mat[i][j];
            }
        }
        return res;
    }

    static int[][] rotate270(int[][] mat) {
        int n = mat.length;
        int[][] res = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[n - j - 1][i] = mat[i][j];
            }
        }
        return res;
    }

    static void printMatrix(int[][] mat) {
        for (int[] row : mat) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of matrix: ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Rotate Matrix by 90 degree: ");
        printMatrix(rotate90(matrix));

        System.out.println("Rotate Matrix by 180 degree: ");
        printMatrix(rotate180(matrix));

        System.out.println("Rotate Matrix by 270 degree: ");
        printMatrix(rotate270(matrix));

    }
}
