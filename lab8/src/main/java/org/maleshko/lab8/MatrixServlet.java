package org.maleshko.lab8;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/calculate")
public class MatrixServlet extends HttpServlet {
    private static final int MINIMUM_DIMENSION = 1;
    private static final int MAXIMUM_DIMENSION = 10;

    private final MatrixCalculator calculator = new MatrixCalculator();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        CalculatorState state = (CalculatorState) session.getAttribute("calculatorState");

        if (state == null || state.getOperation() == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        try {
            MatrixOperation operation = state.getOperation();
            double[][] matrixA = parseMatrix(request, "rowsA", "columnsA", "cellA");
            state.setMatrixA(matrixA);

            double[][] matrixB = null;
            if (operation.needMatrixB()) {
                matrixB = parseMatrix(request, "rowsB", "columnsB", "cellB");
                state.setMatrixB(matrixB);
            }

            double scalar = 0;
            if (operation.needScalar()) {
                scalar = parseNumber(request.getParameter("scalar"));
                state.setScalar(scalar);
            }

            CalculationResult result = switch (operation) {
                case ADD -> calculator.add(matrixA, matrixB);
                case SUBTRACT -> calculator.subtract(matrixA, matrixB);
                case MULTIPLY -> calculator.multiply(matrixA, matrixB);
                case SCALAR -> calculator.multiplyByScalar(matrixA, scalar);
                case TRANSPOSE -> calculator.transpose(matrixA);
            };

            state.setResult(result);
        } catch (IllegalArgumentException exception) {
            state.setErrorMessage(exception.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/");
    }

    private double[][] parseMatrix(
            HttpServletRequest request,
            String rowsParameter,
            String columnsParameter,
            String cellsParameter
    ) {
        int rowCount = parseDimension(request.getParameter(rowsParameter));
        int columnCount = parseDimension(request.getParameter(columnsParameter));
        String[] cellValues = request.getParameterValues(cellsParameter);

        if (cellValues == null || cellValues.length != rowCount * columnCount) {
            throw new IllegalArgumentException("Кількість клітинок не відповідає розміру матриці");
        }

        double[][] matrix = new double[rowCount][columnCount];
        int cellIndex = 0;
        for (int row = 0; row < rowCount; row++) {
            for (int column = 0; column < columnCount; column++) {
                matrix[row][column] = parseNumber(cellValues[cellIndex]);
                cellIndex++;
            }
        }
        return matrix;
    }

    private int parseDimension(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Не вказано розмір матриці");
        }
        try {
            int dimension = Integer.parseInt(value.trim());
            if (dimension < MINIMUM_DIMENSION || dimension > MAXIMUM_DIMENSION) {
                throw new IllegalArgumentException(
                        "Розмір матриці має бути від " + MINIMUM_DIMENSION + " до " + MAXIMUM_DIMENSION
                );
            }
            return dimension;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Розмір матриці має бути цілим числом");
        }
    }

    private double parseNumber(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Усі числові поля мають бути заповнені");
        }
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Некоректне числове значення: " + value);
        }
    }
}
