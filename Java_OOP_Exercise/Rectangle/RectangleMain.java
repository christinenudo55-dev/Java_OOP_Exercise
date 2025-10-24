package Rectangle;


    public class RectangleMain {
    public static void main(String[] args) {
        // Create a Rectangle object using the constructor
        Rectangle rect = new Rectangle(9.0, 2.0);

        // Display original values
        System.out.println("Original Width: " + rect.getWidth());
        System.out.println("Original Height: " + rect.getHeight());
        System.out.println("Area: " + rect.getArea());
        System.out.println("Perimeter: " + rect.getPerimeter());

        // Modify the width and height
        rect.setWidth(6.5);
        rect.setHeight(3.5);

        // Display updated values
        System.out.println("\nAfter modifying dimensions:");
        System.out.println("Updated Width: " + rect.getWidth());
        System.out.println("Updated Height: " + rect.getHeight());
        System.out.println("Area: " + rect.getArea());
        System.out.println("Perimeter: " + rect.getPerimeter());
    }
}

