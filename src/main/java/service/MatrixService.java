package service;

import repository.MatrixRepository;

public class MatrixService {

    private MatrixRepository repository;

    public MatrixService() {
        repository = new MatrixRepository();
    }

    public boolean isSameSize(int[][] matrix1, int[][] matrix2) {

        return matrix1.length == matrix2.length
                && matrix1[0].length == matrix2[0].length;

    }

    public boolean canMultiply(int[][] matrix1, int[][] matrix2) {

        return matrix1[0].length == matrix2.length;

    }

    public int[][] additionMatrix(int[][] matrix1, int[][] matrix2) {

        if (!isSameSize(matrix1, matrix2)) {
            return null;
        }

        return repository.additionMatrix(matrix1, matrix2);

    }

    public int[][] subtractionMatrix(int[][] matrix1, int[][] matrix2) {

        if (!isSameSize(matrix1, matrix2)) {
            return null;
        }

        return repository.subtractionMatrix(matrix1, matrix2);

    }

    public int[][] multiplicationMatrix(int[][] matrix1, int[][] matrix2) {

        if (!canMultiply(matrix1, matrix2)) {
            return null;
        }

        return repository.multiplicationMatrix(matrix1, matrix2);

    }

}