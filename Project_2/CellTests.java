/*
 File Name: CellTests.java
 Author: Simon Lartey
 Date: 09/30/2024
 Description: This file contains the tests for all the cell classes
 How to run: Java ea- CellTests
 */




import java.util.ArrayList;

public class CellTests {
    
    public static void cellTests() {
        // Start testing
        System.out.println("========================================");
        System.out.println("            CELL CLASS TESTS           ");
        System.out.println("========================================");

        // Test Case 0: Testing the default and parameterized constructors
        runTestCase0();

        // Test Case 1: Testing the getAlive() method
        runTestCase1();

        // Test Case 2: Testing the setAlive() method
        runTestCase2();

        // Test Case 3: Testing the updateState() method
        runTestCase3();

        // End of testing
        System.out.println("========================================");
        System.out.println("         TESTING COMPLETED!            ");
        System.out.println("========================================");
    }

    private static void runTestCase0() {
        System.out.println("\n--- TEST CASE 0: Constructors ---");
        
        Cell cell1 = new Cell();         // Default constructor, cell is dead
        Cell cell2 = new Cell(true);     // Cell is alive
        Cell cell3 = new Cell(false);    // Cell is dead

        // Display results
        displayCellStatus("cell1", cell1);
        displayCellStatus("cell2", cell2);
        displayCellStatus("cell3", cell3);

        // Verify cells were created correctly
        assert cell1 != null : "Error: Cell() constructor failed.";
        assert cell2 != null : "Error: Cell(boolean alive) constructor failed.";
        assert cell3 != null : "Error: Cell(boolean alive) constructor failed.";
        assert !cell1.getAlive() : "Error: cell1 should be dead.";
        assert cell2.getAlive() : "Error: cell2 should be alive.";
        assert !cell3.getAlive() : "Error: cell3 should be dead.";
    }

    private static void runTestCase1() {
        System.out.println("\n--- TEST CASE 1: getAlive() ---");
        
        Cell cell1 = new Cell();         // Dead cell
        Cell cell2 = new Cell(true);     // Alive cell

        // Display results
        System.out.printf("Cell 1 alive status: %s%n", cell1.getAlive() ? "Alive" : "Dead");
        System.out.printf("Cell 2 alive status: %s%n", cell2.getAlive() ? "Alive" : "Dead");

        // Verify the getAlive() method
        assert !cell1.getAlive() : "Error: Cell 1 should be dead.";
        assert cell2.getAlive() : "Error: Cell 2 should be alive.";
    }

    private static void runTestCase2() {
        System.out.println("\n--- TEST CASE 2: setAlive() ---");
        
        Cell cell = new Cell();  // Create a dead cell

        // Display initial status
        System.out.printf("Initial status of the cell: %s%n", cell.getAlive() ? "Alive" : "Dead");
        cell.setAlive(true);  // Set the cell to alive
        System.out.printf("Status after setting alive: %s%n", cell.getAlive() ? "Alive" : "Dead");

        // Verify setAlive method
        assert cell.getAlive() : "Error: Cell should be alive after setAlive(true).";
        cell.setAlive(false); // Set to dead
        assert !cell.getAlive() : "Error: Cell should be dead after setAlive(false).";
    }

    private static void runTestCase3() {
        System.out.println("\n--- TEST CASE 3: updateState() ---");
        
        Cell deadCell = new Cell();        // Dead cell
        Cell liveCell = new Cell(true);    // Alive cell

        // Prepare neighbor cells for testing
        ArrayList<Cell> neighbors1 = createNeighbors(1, 7);  // 1 live, 7 dead
        ArrayList<Cell> neighbors2 = createNeighbors(2, 6);  // 2 live, 6 dead
        ArrayList<Cell> neighbors3 = createNeighbors(3, 5);  // 3 live, 5 dead
        ArrayList<Cell> neighbors4 = createNeighbors(4, 4);  // 4 live, 4 dead

        // Test live cell updates
        System.out.println("Testing live cell updates:");
        testLiveCellUpdate(liveCell, neighbors1, false);
        liveCell.setAlive(true);
        testLiveCellUpdate(liveCell, neighbors2, true);
        liveCell.setAlive(true);
        testLiveCellUpdate(liveCell, neighbors3, true);
        liveCell.setAlive(true);
        testLiveCellUpdate(liveCell, neighbors4, false);

        // Test dead cell updates
        System.out.println("Testing dead cell updates:");
        testDeadCellUpdate(deadCell, neighbors1, false);
        testDeadCellUpdate(deadCell, neighbors2, false);
        testDeadCellUpdate(deadCell, neighbors3, true);
        testDeadCellUpdate(deadCell, neighbors4, false);
    }

    // Helper method to create neighbors with a given number of alive and dead cells
    private static ArrayList<Cell> createNeighbors(int aliveCount, int deadCount) {
        ArrayList<Cell> neighbors = new ArrayList<>();
        for (int i = 0; i < aliveCount; i++) {
            neighbors.add(new Cell(true)); // Add alive cells
        }
        for (int i = 0; i < deadCount; i++) {
            neighbors.add(new Cell()); // Add dead cells
        }
        return neighbors;
    }

    // Helper method to display cell status
    private static void displayCellStatus(String cellName, Cell cell) {
        System.out.printf("%s status: %s%n", cellName, cell.getAlive() ? "Alive" : "Dead");
    }

    // Helper method to test updateState for a live cell
    private static void testLiveCellUpdate(Cell liveCell, ArrayList<Cell> neighbors, boolean expectedStatus) {
        liveCell.updateState(neighbors);
        assert liveCell.getAlive() == expectedStatus : "Error: Live cell state mismatch.";
        System.out.printf("Live cell updated status: %s%n", liveCell.getAlive() ? "Alive" : "Dead");
    }

    // Helper method to test updateState for a dead cell
    private static void testDeadCellUpdate(Cell deadCell, ArrayList<Cell> neighbors, boolean expectedStatus) {
        deadCell.updateState(neighbors);
        assert deadCell.getAlive() == expectedStatus : "Error: Dead cell state mismatch.";
        System.out.printf("Dead cell updated status: %s%n", deadCell.getAlive() ? "Alive" : "Dead");
    }

    /**
     * The main entry point into the program.
     * @param args An array of Strings denoting the command-line arguments passed to the program.
     */
    public static void main(String[] args) {
        cellTests(); // Run the cell tests
    }
}
