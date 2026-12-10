<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.maleshko.lab8.CalculationResult" %>
<%@ page import="org.maleshko.lab8.CalculatorState" %>
<%@ page import="org.maleshko.lab8.MatrixOperation" %>

<%
    CalculatorState state = (CalculatorState) session.getAttribute("calculatorState");
    if (state == null) {
        state = new CalculatorState();
        session.setAttribute("calculatorState", state);
    }

    String operationParameter = request.getParameter("operation");
    if (operationParameter != null) {
        MatrixOperation parsedOperation = MatrixOperation.fromString(operationParameter);
        if (parsedOperation != null) {
            state.setOperation(parsedOperation);
        }
    }

    MatrixOperation operation = state.getOperation();
    double[][] matrixA = state.getMatrixA();
    double[][] matrixB = state.getMatrixB();
    CalculationResult result = state.getResult();
    String errorMessage = state.getErrorMessage();
%>

<!doctype html>
<html lang="uk">
    <head>
        <meta charset="UTF-8">
        <title>Калькулятор матриць</title>
        <link rel="stylesheet" href="style.css">
    </head>
    <body>
        <h1>Калькулятор матриць</h1>

        <form method="get" class="operations">
            <button type="submit" name="operation" value="add"
                    class="<%= operation == MatrixOperation.ADD ? "active" : "" %>">
                A + B
            </button>
            <button type="submit" name="operation" value="subtract"
                    class="<%= operation == MatrixOperation.SUBTRACT ? "active" : "" %>">
                A - B
            </button>
            <button type="submit" name="operation" value="multiply"
                    class="<%= operation == MatrixOperation.MULTIPLY ? "active" : "" %>">
                A * B
            </button>
            <button type="submit" name="operation" value="scalar"
                    class="<%= operation == MatrixOperation.SCALAR ? "active" : "" %>">
                A * k
            </button>
            <button type="submit" name="operation" value="transpose"
                    class="<%= operation == MatrixOperation.TRANSPOSE ? "active" : "" %>">
                A^T
            </button>
        </form>

        <% if (operation != null) { %>
        <form id="calculator" method="post" action="calculate" data-operation="<%= operation.getOperation() %>">
            <div class="matrices">
                <div id="matrixA" class="card">
                    <h3>Матриця A</h3>
                    <input type="number" name="rowsA" id="rowsA" value="<%= state.getRowsA() %>" min="1" max="10"
                            aria-label="Рядки матриці A" required> x
                    <input type="number" name="columnsA" id="columnsA" value="<%= state.getColumnsA() %>" min="1"
                            max="10"
                            aria-label="Стовпці матриці A" required>
                    <div id="gridA">
                        <% if (matrixA != null) { %>
                        <table>
                            <% for (double[] row : matrixA) { %>
                            <tr>
                                <% for (double cellValue : row) { %>
                                <td><input type="number" step="any" name="cellA" value="<%= cellValue %>"
                                        aria-label="Клітинка матриці A" required></td>
                                <% } %>
                            </tr>
                            <% } %>
                        </table>
                        <% } %>
                    </div>
                </div>

                <% if (operation.needScalar()) { %>
                <div id="scalarBlock" class="card">
                    <h3>Число k</h3>
                    <input type="number" step="any" name="scalar" id="scalar" value="<%= state.getScalar() %>"
                            aria-label="Число k" required>
                </div>
                <% } %>

                <% if (operation.needMatrixB()) { %>
                <div id="matrixB" class="card">
                    <h3>Матриця B</h3>
                    <input type="number" name="rowsB" id="rowsB" value="<%= state.getRowsB() %>" min="1" max="10"
                            aria-label="Рядки матриці B" required> x
                    <input type="number" name="columnsB" id="columnsB" value="<%= state.getColumnsB() %>" min="1"
                            max="10"
                            aria-label="Стовпці матриці B" required>
                    <div id="gridB">
                        <% if (matrixB != null) { %>
                        <table>
                            <% for (double[] row : matrixB) { %>
                            <tr>
                                <% for (double cellValue : row) { %>
                                <td><input type="number" step="any" name="cellB" value="<%= cellValue %>"
                                        aria-label="Клітинка матриці B" required></td>
                                <% } %>
                            </tr>
                            <% } %>
                        </table>
                        <% } %>
                    </div>
                </div>
                <% } %>
            </div>

            <button type="submit">Обчислити</button>
        </form>

        <% if (errorMessage != null) { %>
        <div class="card error">
            <p><%= errorMessage %>
            </p>
        </div>
        <% } %>

        <% if (result != null) { %>
        <div class="card result">
            <h3>Результат</h3>
            <table class="result-matrix">
                <% for (double[] row : result.matrix()) { %>
                <tr>
                    <% for (double cellValue : row) { %>
                    <td><%= cellValue %>
                    </td>
                    <% } %>
                </tr>
                <% } %>
            </table>

            <h3>Хід обчислень</h3>
            <ol class="steps">
                <% for (String step : result.steps()) { %>
                <li><%= step %>
                </li>
                <% } %>
            </ol>
        </div>
        <% } %>
        <% } %>

        <script src="app.js"></script>
    </body>
</html>
