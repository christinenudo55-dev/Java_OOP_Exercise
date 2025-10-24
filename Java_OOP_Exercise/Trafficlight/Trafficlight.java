package Trafficlight;
public class Trafficlight {
    // Attributes
    private String color;
    private int duration; // duration in seconds

    // Constructor
    public Trafficlight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    // Getter methods
    public String getColor() {
        return color;
    }

    public int getDuration() {
        return duration;
    }

    // Setter methods
    public void setColor(String color) {
        this.color = color;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    // Method to change the color
    public void changeColor(String newColor, int newDuration) {
        this.color = newColor;
        this.duration = newDuration;
        System.out.println("\n*****Traffic light changed to " + newColor + " for " + newDuration + " seconds.*****");
    }

    // Method to check if the light is red
    public boolean isRed() {
        return color.equalsIgnoreCase("red");
    }

    // Method to check if the light is green
    public boolean isGreen() {
        return color.equalsIgnoreCase("green");
    }

    // Display light information
    public void displayInfo() {
        System.out.println("Current Color: " + color);
        System.out.println("Duration: " + duration + " seconds");
        System.out.println("-----------------------------");
    }
}
