package controller;

import service.MatrixService;

public class MatrixController {

    private MatrixService service;

    public MatrixController() {
        service = new MatrixService();
    }

    public boolean isSameSize(int[][] matrix1, int[][] matrix2) {
        return service.isSameSize(matrix1, matrix2);
    }

    public boolean canMultiply(int[][] matrix1, int[][] matrix2) {
        return service.canMultiply(matrix1, matrix2);
    }

    public int[][] additionMatrix(int[][] matrix1, int[][] matrix2) {
        return service.additionMatrix(matrix1, matrix2);
    }

    public int[][] subtractionMatrix(int[][] matrix1, int[][] matrix2) {
        return service.subtractionMatrix(matrix1, matrix2);
    }

    public int[][] multiplicationMatrix(int[][] matrix1, int[][] matrix2) {
        return service.multiplicationMatrix(matrix1, matrix2);
    }

}