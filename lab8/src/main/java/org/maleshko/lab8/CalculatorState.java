package org.maleshko.lab8;

public class CalculatorState {
    private MatrixOperation operation;
    private double[][] matrixA;
    private double[][] matrixB;
    private double scalar = 2;
    private CalculationResult result;
    private String errorMessage;

    public MatrixOperation getOperation() {
        return operation;
    }

    public void setOperation(MatrixOperation operation) {
        if (this.operation != operation) {
            this.operation = operation;
            this.result = null;
            this.errorMessage = null;
        }
    }

    public double[][] getMatrixA() {
        return matrixA;
    }

    public void setMatrixA(double[][] matrixA) {
        this.matrixA = matrixA;
    }

    public double[][] getMatrixB() {
        return matrixB;
    }

    public void setMatrixB(double[][] matrixB) {
        this.matrixB = matrixB;
    }

    public double getScalar() {
        return scalar;
    }

    public void setScalar(double scalar) {
        this.scalar = scalar;
    }

    public CalculationResult getResult() {
        return result;
    }

    public void setResult(CalculationResult result) {
        this.result = result;
        this.errorMessage = null;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        this.result = null;
    }

    public int getRowsA() {
        return matrixA != null && matrixA.length > 0 ? matrixA.length : 2;
    }

    public int getColumnsA() {
        return matrixA != null && matrixA.length > 0 ? matrixA[0].length : 2;
    }

    public int getRowsB() {
        return matrixB != null && matrixB.length > 0 ? matrixB.length : 2;
    }

    public int getColumnsB() {
        return matrixB != null && matrixB.length > 0 ? matrixB[0].length : 2;
    }
}
