const calculatorForm = document.getElementById("calculator");

if (calculatorForm) {
    const operation = calculatorForm.dataset.operation;
    const rowsAInput = document.getElementById("rowsA");
    const columnsAInput = document.getElementById("columnsA");
    const rowsBInput = document.getElementById("rowsB");
    const columnsBInput = document.getElementById("columnsB");
    const gridA = document.getElementById("gridA");
    const gridB = document.getElementById("gridB");

    const renderGrid = (grid, rows, columns, fieldName) => {
        if (rows < 1 || columns < 1 || rows > 10 || columns > 10) {
            grid.innerHTML = "";
            return;
        }

        const previousValues = [];
        for (const row of grid.querySelectorAll("tr")) {
            const rowValues = [];
            for (const element of row.querySelectorAll("input")) {
                rowValues.push(element.value);
            }
            previousValues.push(rowValues);
        }

        let html = "<table>";
        for (let row = 0; row < rows; row++) {
            html += "<tr>";
            for (let column = 0; column < columns; column++) {
                const savedValue = previousValues[row]?.[column] ?? "";
                html += `<td><input type="number" step="any" name="${fieldName}" value="${savedValue}" required></td>`;
            }
            html += "</tr>";
        }
        html += "</table>";

        grid.innerHTML = html;
    }

    const updateGrids = (changedInput) => {
        if (operation === "add" || operation === "subtract") {
            if (changedInput === rowsBInput) {
                rowsAInput.value = rowsBInput.value;
            } else {
                rowsBInput.value = rowsAInput.value;
            }

            if (changedInput === columnsBInput) {
                columnsAInput.value = columnsBInput.value;
            } else {
                columnsBInput.value = columnsAInput.value;
            }
        }

        if (operation === "multiply") {
            if (changedInput === rowsBInput) {
                columnsAInput.value = rowsBInput.value;
            } else {
                rowsBInput.value = columnsAInput.value;
            }
        }

        renderGrid(gridA, Number(rowsAInput.value), Number(columnsAInput.value), "cellA");

        if (gridB) {
            renderGrid(gridB, Number(rowsBInput.value), Number(columnsBInput.value), "cellB");
        }
    }

    rowsAInput.addEventListener("input", () => updateGrids(rowsAInput));
    columnsAInput.addEventListener("input", () => updateGrids(columnsAInput));

    if (rowsBInput && columnsBInput) {
        rowsBInput.addEventListener("input", () => updateGrids(rowsBInput));
        columnsBInput.addEventListener("input", () => updateGrids(columnsBInput));
    }

    updateGrids();
}
