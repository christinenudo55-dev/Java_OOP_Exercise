package Circle;

public class Circle {
    private double radius;
    
    // Constructor
    public Circle(double radius) {
        this.radius = radius;
        
    }

    // Setter methods
    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Getter methods
    public double getRadius() {
        return radius;
    }

    // Method to calculate area
    public double getArea() {
        return Math.PI *radius * radius;
    }

    // Method to calculate perimeter
    public double getCircumference() {
        return  2 *Math.PI *radius;
    }
}

