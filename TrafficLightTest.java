class TrafficLight {
    private String color;
    private int duration; // in seconds

    // Constructor
    public TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    // Method to change color
    public void changeColor(String newColor, int newDuration) {
        this.color = newColor;
        this.duration = newDuration;
        System.out.println("Traffic light changed to " + color + " for " + duration + " seconds.");
    }

    // Method to check if red
    public boolean isRed() {
        return color.equalsIgnoreCase("red");
    }

    // Method to check if green
    public boolean isGreen() {
        return color.equalsIgnoreCase("green");
    }

    // Getter methods
    public String getColor() {
        return color;
    }

    public int getDuration() {
        return duration;
    }
}

// Main class to test TrafficLight
public class TrafficLightTest {
    public static void main(String[] args) {
        TrafficLight light = new TrafficLight("Red", 30);

        System.out.println("Current Light: " + light.getColor());
        System.out.println("Is Red? " + light.isRed());
        System.out.println("Is Green? " + light.isGreen());

        // Change to Green
        light.changeColor("Green", 45);

        System.out.println("Current Light: " + light.getColor());
        System.out.println("Is Red? " + light.isRed());
        System.out.println("Is Green? " + light.isGreen());
    }
}
