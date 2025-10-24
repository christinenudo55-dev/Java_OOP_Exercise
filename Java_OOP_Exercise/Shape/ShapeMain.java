package Shape;
public class ShapeMain {
    public static void main(String[] args) {
        // Create objects for each shape
        Rectangle rect = new Rectangle(5, 3);
        Circle circle = new Circle(4);
        Triangle triangle = new Triangle(3, 4, 5);

        // Display results
        System.out.println("=== Rectangle ===");
        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Perimeter: " + rect.calculatePerimeter());

        System.out.println("\n=== Circle ===");
        System.out.println("Area: " + circle.calculateArea());
        System.out.println("Perimeter: " + circle.calculatePerimeter());

        System.out.println("\n=== Triangle ===");
        System.out.println("Area: " + triangle.calculateArea());
        System.out.println("Perimeter: " + triangle.calculatePerimeter());
    }
}

