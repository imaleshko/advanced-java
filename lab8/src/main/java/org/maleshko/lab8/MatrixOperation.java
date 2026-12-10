package org.maleshko.lab8;

public enum MatrixOperation {
    ADD("add"),
    SUBTRACT("subtract"),
    MULTIPLY("multiply"),
    SCALAR("scalar"),
    TRANSPOSE("transpose");

    private final String operation;

    MatrixOperation(String operation) {
        this.operation = operation;
    }

    public String getOperation() {
        return operation;
    }

    public boolean needMatrixB() {
        return this == ADD || this == SUBTRACT || this == MULTIPLY;
    }

    public boolean needScalar() {
        return this == SCALAR;
    }

    public static MatrixOperation fromString(String parameter) {
        if (parameter == null) {
            return null;
        }
        for (MatrixOperation operation : MatrixOperation.values()) {
            if (operation.getOperation().equals(parameter)) {
                return operation;
            }
        }
        return null;
    }
}
