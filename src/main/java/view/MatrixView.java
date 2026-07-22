package view;

import controller.MatrixController;
import model.Matrix;
import util.Validation;

public class MatrixView {

    private final Validation validation;
    private final MatrixController controller;

    public MatrixView() {
        validation = new Validation();
        controller = new MatrixController();
    }

    public void menu() {

        while (true) {

            System.out.println("\n========= Calculator Program =========");
            System.out.println("1. Addition Matrix");
            System.out.println("2. Subtraction Matrix");
            System.out.println("3. Multiplication Matrix");
            System.out.println("4. Exit");

            int choice = validation.inputInt("Your choice: ");

            switch (choice) {

                case 1:
                    additionUI();
                    break;

                case 2:
                    subtractionUI();
                    break;

                case 3:
                    multiplicationUI();
                    break;

                case 4:
                    System.out.println("Exit Program...");
                    return;

                default:
                    System.out.println("Please choose from 1 to 4.");
            }
        }

    }

    private Matrix inputMatrix(String name) {

        System.out.println("\nInput " + name);

        int row = validation.inputInt("Enter Row Matrix: ");
        int col = validation.inputInt("Enter Column Matrix: ");

        Matrix matrix = new Matrix(row, col);

        System.out.println("Enter Matrix:");

        for (int i = 0; i < row; i++) {

            for (int j = 0; j < col; j++) {

                int value = validation.inputInt(
                        "[" + (i + 1) + "][" + (j + 1) + "]: ");

                matrix.setValue(i, j, value);

            }

        }

        return matrix;

    }

    private void displayMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[0].length; j++) {

                System.out.printf("%6d", matrix[i][j]);

            }

            System.out.println();

        }

    }

    private void additionUI() {

        Matrix matrix1 = inputMatrix("Matrix 1");
        Matrix matrix2 = inputMatrix("Matrix 2");

        if (!controller.isSameSize(matrix1.getData(), matrix2.getData())) {
            System.out.println("Two matrices must have the same size.");
            return;
        }

        int[][] result = controller.additionMatrix(
                matrix1.getData(),
                matrix2.getData());

        System.out.println("\n===== RESULT =====");

        displayMatrix(result);

    }

    private void subtractionUI() {

        Matrix matrix1 = inputMatrix("Matrix 1");
        Matrix matrix2 = inputMatrix("Matrix 2");

        if (!controller.isSameSize(matrix1.getData(), matrix2.getData())) {
            System.out.println("Two matrices must have the same size.");
            return;
        }

        int[][] result = controller.subtractionMatrix(
                matrix1.getData(),
                matrix2.getData());

        System.out.println("\n===== RESULT =====");

        displayMatrix(result);

    }

    private void multiplicationUI() {

        Matrix matrix1 = inputMatrix("Matrix 1");
        Matrix matrix2 = inputMatrix("Matrix 2");

        if (!controller.canMultiply(matrix1.getData(), matrix2.getData())) {
            System.out.println("Column Matrix 1 must equal Row Matrix 2.");
            return;
        }

        int[][] result = controller.multiplicationMatrix(
                matrix1.getData(),
                matrix2.getData());

        System.out.println("\n===== RESULT =====");

        displayMatrix(result);

    }

}