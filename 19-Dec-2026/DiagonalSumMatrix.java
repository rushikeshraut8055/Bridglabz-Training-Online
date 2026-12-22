
public class DiagonalSumMatrix {
    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = matrix.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {

            // Primary diagonal
            sum += matrix[i][i];

            // Secondary diagonal
            sum += matrix[i][n - 1 - i];
        }

        // Avoid counting the center element twice
        if (n % 2 != 0) {
            sum -= matrix[n / 2][n / 2];
        }

        System.out.println("Diagonal Sum: " + sum);
    }
}
