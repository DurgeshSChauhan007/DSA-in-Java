public class question1 {
    public static void main(String[] args) {
        int count = 0;

        // Loop through A (1 to 9)
        for (int A = 1; A <= 9; A++) {
            // Loop through B (0 to 9)
            for (int B = 0; B <= 9; B++) {
                // Loop through C (0 to 9)
                for (int C = 0; C <= 9; C++) {
                    int product = A * B * C;
                    if (product > 2 && product < 7) {
                        count++;
                    }
                }
            }
        }

        System.out.println("Total 3-digit numbers with product >2 and <7: " + count);
    }
}
