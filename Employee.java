public class Employee {
    // Attributes
    private String name;
    private String jobTitle;
    private double salary;

    // Constructor
    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    // Method to display employee details
    public void displayInfo() {
        System.out.println("Name: " + name + ", Job Title: " + jobTitle + ", Salary: " + salary);
    }

    // Method to calculate annual salary
    public double calculateAnnualSalary() {
        return salary * 12;
    }

    // Method to update salary (increase by a certain percentage)
    public void updateSalary(double percentage) {
        if (percentage > 0) {
            salary += salary * (percentage / 100);
            System.out.println("Salary updated by " + percentage + "%");
        } else {
            System.out.println("Invalid percentage. Salary not updated.");
        }
    }

    // Main method to test
    public static void main(String[] args) {
        // Create an Employee object
        Employee emp1 = new Employee("Alice", "Software Engineer", 5000);

        // Display initial info
        emp1.displayInfo();
        System.out.println("Annual Salary: " + emp1.calculateAnnualSalary());

        // Update salary by 10%
        emp1.updateSalary(10);

        // Display updated info
        emp1.displayInfo();
        System.out.println("Annual Salary: " + emp1.calculateAnnualSalary());
    }
}
