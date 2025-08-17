import java.util.Scanner;

class Shape {
    double getArea() {
        return 0.0; // Placeholder value; subclasses will override this
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double getArea() {
        return length * width;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of the rectangle: ");
        double length = scanner.nextDouble();

        System.out.print("Enter the width of the rectangle: ");
        double width = scanner.nextDouble();

        Rectangle myRectangle = new Rectangle(length, width);
        double area = myRectangle.getArea();

        System.out.println("Area of the rectangle: " + area);

        scanner.close();
    }
}
