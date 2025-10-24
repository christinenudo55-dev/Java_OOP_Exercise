package Circle;

public class CircleMain {
    public static void main(String[] args) {
        // Create a Rectangle object using the constructor
        Circle circle = new Circle(9.0);

        // Display original values
        System.out.println("Original Radius: " + circle.getRadius());
        System.out.println("Original Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());
      
        // Modify the width and height
        circle.setRadius(10.5);


        // Display updated values
        System.out.println("\nAfter modifying dimensions:");
        System.out.println("Updated Radius: " + circle.getRadius());
        System.out.println("Updated Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());
      
    }
    
}









