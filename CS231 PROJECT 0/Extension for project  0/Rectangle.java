public class Rectangle {
    
    private double width;
    private double height;
    private double x; // x-coordinate for translation
    private double y; // y-coordinate for translation

    // Constructor with width, height, and position
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
        this.x = 0; // Default position (0,0)
        this.y = 0;
    }

    // Constructor for squares (width and height are the same)
    public Rectangle(double size) {
        this(size, size);
    }

    // Getter for width
    public double getWidth() {
        return width;
    }

    // Getter for height
    public double getHeight() {
        return height;
    }

    // Setter for width
    public void setWidth(double width) {
        this.width = width;
    }

    // Setter for height
    public void setHeight(double height) {
        this.height = height;
    }

    // Getter for x position
    public double getX() {
        return x;
    }

    // Getter for y position
    public double getY() {
        return y;
    }

    // Setter for x position
    public void setX(double x) {
        this.x = x;
    }

    // Setter for y position
    public void setY(double y) {
        this.y = y;
    }

    // Method to compute the diagonal of the rectangle
    public double computeDiagonal() {
        return Math.sqrt(Math.pow(width, 2) + Math.pow(height, 2));
    }

    // Method to scale the rectangle by a scaling factor
    public void scale(double factor) {
        this.width *= factor;
        this.height *= factor;
    }

    // Method to rotate the rectangle by 90 degrees (swaps width and height)
    public void rotate90() {
        double temp = this.width;
        this.width = this.height;
        this.height = temp;
    }

    // Method to translate (move) the rectangle by dx (change in x) and dy (change in y)
    public void translate(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    // Returns string representation of the rectangle, including its height, width, position, and diagonal
    @Override
    public String toString() {
        return String.format("Height: %.1f, Width: %.1f, Position: (%.1f, %.1f), Diagonal: %.15f", height, width, x, y, computeDiagonal());
    }
}
