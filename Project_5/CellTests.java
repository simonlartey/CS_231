/*
 * File Name:   CellTests.java
 * Author:      Simon Lartey
 * Date:        10/27/24
 * Description: Unit tests for the Cell class, covering constructors, 
 *              value manipulation, locking behavior, and string representation.
 * How to Run:  Execute with: java -ea CellTests (assertions enabled).
 */

public class CellTests {

    /**
     * Executes tests for the Cell class.
     */
    public static void cellTests() {
        // Case 0: Testing Cell(int, int, int) and Cell(int, int, int, boolean)
        {
            System.out.println("--CASE 0: TESTING CELL(INT, INT, INT) AND CELL(INT, INT, INT, BOOLEAN)--");
            Cell cell1 = new Cell(1, 1, 7);
            Cell cell2 = new Cell(2, 3, 9, true);

            System.out.println("Cell 1: " + cell1);
            System.out.println("Cell 2: " + cell2);

            assert cell1 != null : "Error in Cell::Cell(int, int, int)";
            assert cell2 != null : "Error in Cell::Cell(int, int, int, boolean)";
            assert !cell1.isLocked() : "Error in Cell::Cell(int, int, int)";
            assert cell2.isLocked() : "Error in Cell::Cell(int, int, int, boolean)";
        }

        // Case 1: Testing getRow() and getColumn()
        {
            System.out.println("\n--CASE 1: TESTING GETROW() AND GETCOLUMN()--");
            Cell cell = new Cell(3, 4, 5, false);

            System.out.println("Cell: " + cell);

            assert cell.getRow() == 3 : "Error in Cell::getRow()";
            assert cell.getColumn() == 4 : "Error in Cell::getColumn()";
        }

        // Case 2: Testing getValue() and setValue()
        {
            System.out.println("\n--CASE 2: TESTING GETVALUE() AND SETVALUE()--");
            Cell cell1 = new Cell(1, 1, 7, false);
            Cell cell2 = new Cell(1, 1, 7, false);

            System.out.println("Cell1: " + cell1);
            System.out.println("Cell2 before: " + cell2);

            cell2.setValue(9);

            System.out.println("Cell2 after: " + cell2);

            assert cell1.getValue() == 7 : "Error in Cell::getValue()";
            assert cell2.getValue() == 9 : "Error in Cell::setValue()";
        }

        // Case 3: Testing isLocked() and setLocked()
        {
            System.out.println("\n--CASE 3: TESTING ISLOCKED() AND SETLOCKED()--");
            Cell cell1 = new Cell(1, 2, 3, false);
            Cell cell2 = new Cell(1, 2, 3, false);

            cell2.setLocked(true);

            System.out.println("Cell1: " + cell1);
            System.out.println("Cell2: " + cell2);

            assert !cell1.isLocked() : "Error in Cell::isLocked()";
            assert cell2.isLocked() : "Error in Cell::setLocked()";
        }

        // Case 4: Testing toString()
        {
            System.out.println("\n--CASE 4: TESTING TOSTRING()--");
            Cell cell = new Cell(1, 1, 2, true);

            System.out.println("Cell: " + cell);

            assert cell.toString().equals("2") : "Error in Cell::toString()";
        }

        System.out.println("\n** Done testing Cell! **");
    }

    /**
     * The main entry point into the program.
     *
     * @param args Command-line arguments.
     */
    public static void main(String[] args) {
        cellTests();
    }
}

