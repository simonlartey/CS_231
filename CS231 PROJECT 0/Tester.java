


/*
 Simon Lartey
 CS231 
 project 0
 This Tester class is used to verify the functionality of the Rectangle class. 
 It tests creating rectangles, setting/getting height and width, computing 
 diagonals, and printing string representations of rectangles and squares.
 */




 //Test method to demonstrate Rectangle class functionality 

public class Tester {

    
    public static void testRectangle() {
        // Creates a rectangle with width 3 and height 7
        Rectangle rectangle = new Rectangle(3, 7);

       
        

        // set the height of the rectangle to 4 and verify the chage
        rectangle.setHeight(4);
        double height = rectangle.getHeight();
        System.out.println("Height: " + height); 

        // Calculates and displays the diagonal
        double diagonal = rectangle.computeDiagonal();
        System.out.println("Diagonal: " + diagonal); 

        // Creates a square using the single parameter constructor
        Rectangle square = new Rectangle(2.2);

        // Get the height and width of the square and verify the dimensions of the square
        double squareHeight = square.getHeight();
        double squareWidth = square.getWidth();
        System.out.println("Height: " + squareHeight); 
        System.out.println("Width: " + squareWidth);   

        // Display a representation of the square 
        System.out.println(square); 
    }

    
    public static void main(String[] args) {
        // Run initial rectangle tests
        testRectangle();

        // Create an array to store the Rectangle objects
        Rectangle[] rectangles = new Rectangle[4];

        // Populate the array with squares of increasing size
        for (int i = 0; i < rectangles.length; i++) {
            rectangles[i] = new Rectangle(i + 1);
        }

        // Use another indexed for loop to print each square in order
        for (int i = 0; i < rectangles.length; i++) {
            System.out.println(rectangles[i]);
        }

        // modify the last rectangle in the list to be of size 5x5 instead of 4x4
        rectangles[rectangles.length - 1] = new Rectangle(5);

        // display the updated rectangle array
        for (int i = 0; i < rectangles.length; i++) {
            System.out.println(rectangles[i]);
        }
    }
}



	 



     


     