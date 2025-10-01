public class Tester {

    // Test method to demonstrate Rectangle class functionality
    public static void testRectangle() {
        // Creates a rectangle with width 3 and height 7
        Rectangle rectangle = new Rectangle(3, 7);
        System.out.println("Original Rectangle: " + rectangle);

        // Scale the rectangle by a factor of 2
        rectangle.scale(2);
        System.out.println("Scaled Rectangle (factor of 2): " + rectangle);

        // Rotate the rectangle by 90 degrees
        rectangle.rotate90();
        System.out.println("Rotated Rectangle by 90 degrees: " + rectangle);

        // Translate the rectangle by (5, 10)
        rectangle.translate(5, 10);
        System.out.println("Translated Rectangle by (5, 10): " + rectangle);

        // Test with a square
        Rectangle square = new Rectangle(4);
        System.out.println("Original Square: " + square);

        // Scale, rotate, and translate the square
        square.scale(1.5);
        square.rotate90();
        square.translate(-3, 2);
        System.out.println("Modified Square: " + square);
    }

    public static void main(String[] args) {
        // Run initial rectangle tests
        testRectangle();

        // Create an array to store Rectangle objects
        Rectangle[] rectangles = new Rectangle[4];

        // Populate the array with squares of increasing size
        for (int i = 0; i < rectangles.length; i++) {
            rectangles[i] = new Rectangle(i + 1);
        }

        // Use another loop to print each square
        for (int i = 0; i < rectangles.length; i++) {
            System.out.println("Rectangle " + (i + 1) + ": " + rectangles[i]);
        }

        // Modify the last rectangle in the array to be 5x5 instead of 4x4
        rectangles[rectangles.length - 1] = new Rectangle(5);

        // Display the updated rectangle array
        System.out.println("\nAfter modifying the last rectangle:");
        for (int i = 0; i < rectangles.length; i++) {
            System.out.println("Rectangle " + (i + 1) + ": " + rectangles[i]);
        }
    }
}
