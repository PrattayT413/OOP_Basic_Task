public class Person {
    // Attributes
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display info
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // Main method
    public static void main(String[] args) {
        // Create two instances of Person
        Person person1 = new Person("Prattay", 20);
        Person person2 = new Person("Arko", 22);

        // Print their details
        person1.displayInfo();
        person2.displayInfo();
    }
}
