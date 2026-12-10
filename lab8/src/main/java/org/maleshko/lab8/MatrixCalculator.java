package org.maleshko.lab8;

import java.util.ArrayList;
import java.util.List;

public class MatrixCalculator {
    public CalculationResult add(double[][] matrixA, double[][] matrixB) {
        if (isEmpty(matrixA, matrixB)) {
            throw new IllegalArgumentException("Матриця не може бути порожньою або null");
        }

        if (isMatrixSizeNotEqual(matrixA, matrixB)) {
            throw new IllegalArgumentException("Розмір матриць різний");
        }

        final int rowCount = matrixA.length;
        final int columnCount = matrixA[0].length;

        double[][] resultMatrix = new double[rowCount][columnCount];
        List<String> steps = new ArrayList<>();
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                resultMatrix[i][j] = matrixA[i][j] + matrixB[i][j];
                steps.add(String.format("%d, %d = %s + %s = %s", i + 1, j + 1, matrixA[i][j], matrixB[i][j], resultMatrix[i][j]));
            }
        }

        return new CalculationResult(resultMatrix, steps);
    }

    public CalculationResult subtract(double[][] matrixA, double[][] matrixB) {
        if (isEmpty(matrixA, matrixB)) {
            throw new IllegalArgumentException("Матриця не може бути порожньою або null");
        }

        if (isMatrixSizeNotEqual(matrixA, matrixB)) {
            throw new IllegalArgumentException("Розмір матриць різний");
        }

        final int rowCount = matrixA.length;
        final int columnCount = matrixA[0].length;

        double[][] resultMatrix = new double[rowCount][columnCount];
        List<String> steps = new ArrayList<>();
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                resultMatrix[i][j] = matrixA[i][j] - matrixB[i][j];
                steps.add(String.format("%d, %d = %s - %s = %s", i + 1, j + 1, matrixA[i][j], matrixB[i][j], resultMatrix[i][j]));
            }
        }

        return new CalculationResult(resultMatrix, steps);
    }

    public CalculationResult multiply(double[][] matrixA, double[][] matrixB) {
        if (isEmpty(matrixA, matrixB)) {
            throw new IllegalArgumentException("Матриця не може бути порожньою або null");
        }

        if (matrixA[0].length != matrixB.length) {
            throw new IllegalArgumentException("Кількість стовпців матриці A має дорівнювати кількості рядків матриці B");
        }

        final int rowCount = matrixA.length;
        final int columnCount = matrixB[0].length;
        final int common = matrixA[0].length;

        double[][] resultMatrix = new double[rowCount][columnCount];
        List<String> steps = new ArrayList<>();

        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                double sum = 0;
                StringBuilder expression = new StringBuilder();

                for (int n = 0; n < common; n++) {
                    double valueA = matrixA[i][n];
                    double valueB = matrixB[n][j];
                    sum += valueA * valueB;

                    if (n > 0) {
                        expression.append(" + ");
                    }
                    expression.append(valueA).append(" * ").append(valueB);
                }
                resultMatrix[i][j] = sum;
                steps.add(String.format("%d, %d = %s = %s", i + 1, j + 1, expression, sum));
            }
        }

        return new CalculationResult(resultMatrix, steps);
    }

    public CalculationResult multiplyByScalar(double[][] matrix, double scalar) {
        if (isEmpty(matrix)) {
            throw new IllegalArgumentException("Матриця не може бути порожньою або null");
        }

        final int rowCount = matrix.length;
        final int columnCount = matrix[0].length;

        double[][] resultMatrix = new double[rowCount][columnCount];
        List<String> steps = new ArrayList<>();

        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                resultMatrix[i][j] = matrix[i][j] * scalar;
                steps.add(String.format("%d, %d = %s * %s = %s", i + 1, j + 1, matrix[i][j], scalar, resultMatrix[i][j]));
            }
        }

        return new CalculationResult(resultMatrix, steps);
    }

    public CalculationResult transpose(double[][] matrix) {
        if (isEmpty(matrix)) {
            throw new IllegalArgumentException("Матриця не може бути порожньою або null");
        }

        final int rowCount = matrix.length;
        final int columnCount = matrix[0].length;

        double[][] resultMatrix = new double[columnCount][rowCount];
        List<String> steps = new ArrayList<>();
        for (int i = 0; i < columnCount; i++) {
            for (int j = 0; j < rowCount; j++) {
                resultMatrix[i][j] = matrix[j][i];
                steps.add(String.format("%d, %d = A[%d, %d] = %s", i + 1, j + 1, j + 1, i + 1, resultMatrix[i][j]));
            }
        }

        return new CalculationResult(resultMatrix, steps);
    }

    private boolean isEmpty(double[][] matrixA) {
        return matrixA == null || matrixA.length == 0 || matrixA[0].length == 0;
    }

    private boolean isEmpty(double[][] matrixA, double[][] matrixB) {
        return isEmpty(matrixA) || isEmpty(matrixB);
    }

    private boolean isMatrixSizeNotEqual(double[][] matrixA, double[][] matrixB) {
        return matrixA.length != matrixB.length || matrixA[0].length != matrixB[0].length;
    }
}
