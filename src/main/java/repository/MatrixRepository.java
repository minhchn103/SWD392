package repository;

public class MatrixRepository {

    public int[][] additionMatrix(int[][] matrix1, int[][] matrix2) {

        int row = matrix1.length;
        int col = matrix1[0].length;

        int[][] result = new int[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }

        return result;
    }

    public int[][] subtractionMatrix(int[][] matrix1, int[][] matrix2) {

        int row = matrix1.length;
        int col = matrix1[0].length;

        int[][] result = new int[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                result[i][j] = matrix1[i][j] - matrix2[i][j];
            }
        }

        return result;
    }

    public int[][] multiplicationMatrix(int[][] matrix1, int[][] matrix2) {

        int row = matrix1.length;
        int col = matrix2[0].length;
        int common = matrix1[0].length;

        int[][] result = new int[row][col];

        for (int i = 0; i < row; i++) {

            for (int j = 0; j < col; j++) {

                int sum = 0;

                for (int k = 0; k < common; k++) {

                    sum += matrix1[i][k] * matrix2[k][j];

                }

                result[i][j] = sum;

            }

        }

        return result;

    }

}