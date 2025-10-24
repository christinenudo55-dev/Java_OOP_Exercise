package Trafficlight;
public class TrafficlightMain {
    public static void main(String[] args) {
        // Create a TrafficLight object
        Trafficlight light = new Trafficlight("Red", 30);

        // Display initial info
        System.out.println("Initial Traffic Light State:");
        light.displayInfo();

        // Check color status
        if (light.isRed()) {    
            System.out.println("STOP! The light is Red.");
        }

        // Change color to green
        light.changeColor("Green", 45);

        // Check color status again
        if (light.isGreen()) {
            System.out.println("GO! The light is Green.\n");
        }

        // Change color to yellow
        light.changeColor("Yellow", 10);
        System.out.println("CAUTION! The light is Yellow.\n");

        // Display final info
        System.out.println("Final Traffic Light State:");
        light.displayInfo();
    }
}
