/*
 File Name: LandscapeTests.java
 Author: Simon Lartey
 Date: 09/30/2024
 Description: This class contains all the tests for the Landscape class
 How to run: Java -ea LandscapeTests
 */




import java.util.ArrayList;

public class LandscapeTests {
    /**
     * Executes tests for the Landscape class.
     */
    public static void landscapeTests() {
        String divider = "==============================";
        
        // case 1: testing Landscape(int, int)
        {
            // --set up--
            System.out.printf("%s\nCASE 1: TESTING LANDSCAPE(INT, INT)\n%s\n", divider, divider);
            Landscape landscape1 = new Landscape(2, 4);
            Landscape landscape2 = new Landscape(10, 10);

            // --verify--
            System.out.printf("Landscape 1 (2x4):\n%s\n", landscape1);
            System.out.printf("Landscape 2 (10x10):\n%s\n", landscape2);

            // --test--
            assert landscape1 != null : "Error in Landscape::Landscape(int, int)";
            assert landscape2 != null : "Error in Landscape::Landscape(int, int)";
        }

        // case 2: testing Landscape(int, int, double)
        {
            // --set up--
            System.out.printf("\n%s\nCASE 2: TESTING LANDSCAPE(INT, INT, DOUBLE)\n%s\n", divider, divider);
            Landscape landscape1 = new Landscape(10, 10, 0.5);
            Landscape landscape2 = new Landscape(10, 10, 1.0);

            // --verify--
            System.out.printf("Landscape 1 (10x10, density 0.5):\n%s\n", landscape1);
            System.out.printf("Landscape 2 (10x10, density 1.0):\n%s\n", landscape2);

            // --test--
            assert landscape1 != null : "Error in Landscape::Landscape(int, int, double)";
            assert landscape2 != null : "Error in Landscape::Landscape(int, int, double)";
        }

        // case 3: testing reset()
        {
            // --set up--
            System.out.printf("\n%s\nCASE 3: TESTING RESET()\n%s\n", divider, divider);
            Landscape landscape = new Landscape(10, 10, 1.0);

            // --verify--
            System.out.printf("Original Landscape:\n%s\n", landscape);

            // store the original state of landscape as string for testing
            String originalLandscape = landscape.toString();

            // modify the landscape using advance method() (i.e. the only means of modifying landscape after construction)
            landscape.advance();
            System.out.printf("Modified Landscape:\n%s\n", landscape);

            // reset the landscape and store state after reset as a string for testing
            landscape.reset();
            System.out.printf("Landscape After Reset:\n%s\n", landscape);
            String resetLandscape = landscape.toString();

            // --test--
            assert landscape != null : "Error in Landscape::reset()";
            assert originalLandscape.equals(resetLandscape) : "Error in Landscape::reset()";
        }

        // case 4: testing getRows()
        {
            // --set up--
            System.out.printf("\n%s\nCASE 4: TESTING GETROWS()\n%s\n", divider, divider);
            Landscape landscape = new Landscape(15, 16);

            // --verify--
            System.out.printf("Landscape with 15 rows:\n%s\n", landscape);

            // --test--
            assert landscape.getRows() == 15 : "Error in Landscape::getRows()";
        }

        // case 5: testing getCols()
        {
            // --set up--
            System.out.printf("\n%s\nCASE 5: TESTING GETCOLS()\n%s\n", divider, divider);
            Landscape landscape = new Landscape(12, 13);

            // --verify--
            System.out.printf("Landscape with 13 columns:\n%s\n", landscape);

            // --test--
            assert landscape.getCols() == 13 : "Error in Landscape::getCols()";
        }

        // case 6: testing getCell(int, int)
        {
            // --set up--
            System.out.printf("\n%s\nCASE 6: TESTING GETCELL(INT, INT)\n%s\n", divider, divider);
            Landscape landscape = new Landscape(5, 5, 0.25);
            Cell cell = landscape.getCell(2, 3);

            // --verify--
            System.out.printf("Landscape:\n%s\n", landscape);
            System.out.printf("Cell at row 2 column 3: %s\n", cell);

            // --test--
            assert cell != null : "Error in Landscape::getCell(int, int)";
        }

        // case 7: testing getNeighbors()
        {
            // --set up--
            System.out.printf("\n%s\nCASE 7: TESTING GETNEIGHBORS()\n%s\n", divider, divider);
            Landscape landscape = new Landscape(5, 5, 0.3);
            ArrayList<Cell> neighbors1 = landscape.getNeighbors(0, 0);
            ArrayList<Cell> neighbors2 = landscape.getNeighbors(2, 2);
            ArrayList<Cell> neighbors3 = landscape.getNeighbors(2, 4);

            // --verify--
            System.out.printf("Landscape:\n%s\n", landscape);
            System.out.printf("Neighbors of cell at row 0 column 0: %s\n", neighbors1);
            System.out.printf("Neighbors of cell at row 2 column 2: %s\n", neighbors2);
            System.out.printf("Neighbors of cell at row 2 column 4: %s\n", neighbors3);

            // --test--
            assert neighbors1.size() == 3 : "Error in Landscape::getNeighbors()";
            assert neighbors2.size() == 8 : "Error in Landscape::getNeighbors()";
            assert neighbors3.size() == 5 : "Error in Landscape::getNeighbors()";
        }

        // case 8: testing advance()
        {
            // --set up--
            System.out.printf("\n%s\nCASE 8: TESTING ADVANCE()\n%s\n", divider, divider);
            Landscape landscape = new Landscape(5, 5, 0.3);

            // --verify--
            String beforeAdvance = landscape.toString();
            System.out.printf("Landscape Before Advance:\n%s\n", beforeAdvance);
            landscape.advance();
            String afterAdvance = landscape.toString();
            System.out.printf("Landscape After Advance:\n%s\n", afterAdvance);

            // --test--
            assert !beforeAdvance.equals(afterAdvance) : "Error in Landscape::advance()";
        }

        System.out.printf("\n%s\n*** Done testing Landscape! ***\n%s\n", divider, divider);
    }

    /**
     * The main entry point into the program.
     * @param args An array of Strings denoting the command-line arguments passed to the program.
     */
    public static void main(String[] args) {
        landscapeTests();
    }
}
