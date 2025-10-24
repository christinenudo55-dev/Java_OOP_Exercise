package Shape;
// Abstract class Shape
public abstract class Shape {
    // Abstract methods
    public abstract double calculateArea();
    public abstract double calculatePerimeter();

    // Common method (optional)
    public void display() {
        System.out.println("This is a shape.");
    }
}
