public class Dog {
    // Attributes
    private String name;
    private String breed;

    // Constructor
    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    // Method to display info
    public void displayInfo() {
        System.out.println("Name: " + name + ", Breed: " + breed);
    }

    // Main method
    public static void main(String[] args) {
        // Create two Dog objects
        Dog dog1 = new Dog("Max", "Bulldog");
        Dog dog2 = new Dog("Bella", "Labrador");

        // Display original info
        System.out.println("Original Dog Info:");
        dog1.displayInfo();
        dog2.displayInfo();

        // Modify attributes using setters
        dog1.setName("Rocky");
        dog1.setBreed("German Shepherd");

        dog2.setName("Lucy");
        dog2.setBreed("Golden Retriever");

        // Display updated info
        System.out.println("\nUpdated Dog Info:");
        dog1.displayInfo();
        dog2.displayInfo();
    }
}

