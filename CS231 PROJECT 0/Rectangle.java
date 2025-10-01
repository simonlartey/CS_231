
/*
Simon Lartey
CS231
LAB 0
This class represents a Rectangle with methods to calculate
its width, height, and diagonal, and allows for the creation
of both rectangles and squares.
*/

 //A rectangle class with a width and height
 
public class Rectangle {
    
    private double width;
    private double height;

    // Constructor with width and height. 
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Constructor for squares (width and height are the same)
    public Rectangle(double size) {
        this.width = size;
        this.height = size;
    }

    // Getter for width. this returns the width of the rectangle
    public double getWidth() {
        return width;
    }

    // Getter for height. this returns the height of the rectangle
    public double getHeight() {
        return height;
    }

    // Setter for width.  this sets the width of the rectangle with the new with the new width.
    public void setWidth(double width) {
        this.width = width;
    }

    //  setter for height. this sets the height of the rectangle with the new with the new height
    public void setHeight(double height) {
        this.height = height; // Correctly setting the height field
    }

    // Method to compute the diagonal of the rectangle.
    public double computeDiagonal() {
        
        return Math.sqrt(Math.pow(width, 2) + Math.pow(height, 2));
    }

    // Returns string representation of the rectangle, including its height, width and diagonal
    
	public String toString() {
		return String.format("Height: %.1f, Width: %.1f, Diagonal: %.15f", height, width, computeDiagonal());
	}
	
}



	