import java.util.ArrayList;

class Student {
    private String name;
    private String grade;
    private ArrayList<String> courses;

    // Constructor
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    // Add a course
    public void addCourse(String course) {
        if (!courses.contains(course)) {
            courses.add(course);
            System.out.println(course + " added for " + name);
        } else {
            System.out.println(name + " is already enrolled in " + course);
        }
    }

    // Remove a course
    public void removeCourse(String course) {
        if (courses.contains(course)) {
            courses.remove(course);
            System.out.println(course + " removed from " + name + "'s courses");
        } else {
            System.out.println(name + " is not enrolled in " + course);
        }
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getGrade() {
        return grade;
    }

    public ArrayList<String> getCourses() {
        return courses;
    }

    // Display student info
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses: " + courses);
    }
}

// Main class to test
public class StudentTest {
    public static void main(String[] args) {
        Student student1 = new Student("Alice", "10th");
        Student student2 = new Student("Bob", "11th");

        // Add courses
        student1.addCourse("Math");
        student1.addCourse("Physics");
        student1.addCourse("Math"); // Duplicate test

        student2.addCourse("Chemistry");
        student2.addCourse("Biology");

        // Remove courses
        student1.removeCourse("Physics");
        student2.removeCourse("Math"); // Not enrolled test

        // Display student info
        student1.displayInfo();
        student2.displayInfo();
    }
}
