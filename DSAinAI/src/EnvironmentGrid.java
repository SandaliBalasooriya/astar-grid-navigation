// This class represents the grid environment where our robot or agent will navigate.
public class EnvironmentGrid {
    // Define the types of cells our grid can have - either empty or an obstacle.
    enum CellType { EMPTY, OBSTACLE }

    // A 2D array to represent the grid itself, with each cell having a type.
    private final CellType[][] environmentCells;
    // Variables to store the number of rows and columns in the grid.
    private final int gridRows;
    private final int gridColumns;

    // Constructor to initialize the grid with a specified number of rows and columns.
    public EnvironmentGrid(int rows, int columns) {
        // Assign the number of rows and columns based on what's passed in.
        this.gridRows = rows;
        this.gridColumns = columns;
        // Initialize the grid cells array with the specified dimensions.
        this.environmentCells = new CellType[rows][columns];
        // Fill the grid with empty cells to start.
        fillGridWithEmptyCells();
    }

    // A private method to fill the entire grid with EMPTY cells.
    private void fillGridWithEmptyCells() {
        // Iterate over every row.
        for (int row = 0; row < gridRows; row++) {
            // Within each row, iterate over every column.
            for (int column = 0; column < gridColumns; column++) {
                // Set the cell at the current row and column to EMPTY.
                environmentCells[row][column] = CellType.EMPTY;
            }
        }
    }

    // Public method to place an obstacle at a specific row and column in the grid.
    public void placeObstacle(int row, int column) {
        // First, check if the specified location is within the grid bounds.
        if (row >= 0 && row < gridRows && column >= 0 && column < gridColumns) {
            // If it is, set the cell at that location to OBSTACLE.
            environmentCells[row][column] = CellType.OBSTACLE;
        }
    }

    // Method to check if a specific cell is an obstacle.
    public boolean isCellObstacle(int row, int column) {
        // Return true if the cell at the specified location is an OBSTACLE, false otherwise.
        return environmentCells[row][column] == CellType.OBSTACLE;
    }
}
