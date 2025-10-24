package Shape;
public class Triangle extends Shape {
    private double sideA;
    private double sideB;
    private double sideC;

    // Constructor
    public Triangle(double sideA, double sideB, double sideC) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    // Implement abstract methods
    @Override
    public double calculateArea() {
        double s = (sideA + sideB + sideC) / 2; // semi-perimeter
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC)); // Heron's formula
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }
}

