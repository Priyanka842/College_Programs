class Shape {
    // Base class method to calculate area (placeholder implementation)
    double getArea() {
        return 0.0; // Placeholder value; subclasses will override this
    }
}

// Now let's create our Rectangle subclass
class Rectangle extends Shape {
    private double length;
    private double width;

    // Constructor for Rectangle
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Override the getArea() method specifically for rectangles
    @Override
    double getArea() {
        return length * width;
    }
}

public class Main {
    public static void main(String[] args) {
        // Create a rectangle
        Rectangle myRectangle = new Rectangle(5.0, 3.0);

        // Calculate and display the area
        double area = myRectangle.getArea();
        System.out.println("Area of the rectangle: " + area);
    }
}
