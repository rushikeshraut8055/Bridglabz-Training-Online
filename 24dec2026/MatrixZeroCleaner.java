class MatrixZeroCleaner {
    public static void main(String[] args) {

        int[][] matrix = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };

        int rows = matrix.length;
        int columns = matrix[0].length;

        boolean[] zeroRows = new boolean[rows];
        boolean[] zeroColumns = new boolean[columns];

        // First pass: Identify original zeros
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {

                if (matrix[i][j] == 0) {
                    zeroRows[i] = true;
                    zeroColumns[j] = true;
                }
            }
        }

        // Second pass: Set corresponding rows and columns to zero
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {

                if (zeroRows[i] || zeroColumns[j]) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Display updated matrix
        System.out.println("Updated Matrix:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}