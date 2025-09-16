import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

class Employee {
    private String name;
    private double salary;
    private LocalDate hireDate;

    // Constructor
    public Employee(String name, double salary, String hireDateStr) {
        this.name = name;
        this.salary = salary;
        // Convert string to LocalDate (format: yyyy-MM-dd)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.hireDate = LocalDate.parse(hireDateStr, formatter);
    }

    // Method to calculate years of service
    public int getYearsOfService() {
        LocalDate today = LocalDate.now();
        Period period = Period.between(hireDate, today);
        return period.getYears();
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    @Override
    public String toString() {
        return "Employee[Name=" + name + ", Salary=" + salary + ", Hire Date=" + hireDate + "]";
    }
}

// Main class to test
public class EmployeeTest {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Alice", 50000, "2018-06-15");
        Employee emp2 = new Employee("Bob", 75000, "2015-03-20");

        System.out.println(emp1);
        System.out.println("Years of Service: " + emp1.getYearsOfService());

        System.out.println(emp2);
        System.out.println("Years of Service: " + emp2.getYearsOfService());
    }
}
