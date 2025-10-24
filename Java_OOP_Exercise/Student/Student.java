package Student;
import java.util.ArrayList;

public class Student {
    // Attributes
    private String name;
    private String grade;
    private ArrayList<String> courses;

    // Constructor
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getGrade() {
        return grade;
    }

    public ArrayList<String> getCourses() {
        return courses;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    // Method to add a course
    public void addCourse(String course) {
        courses.add(course);
        System.out.println(course + " has been added.");
    }

    // Method to remove a course
    public void removeCourse(String course) {
        if (courses.remove(course)) {
            System.out.println(course + " has been removed.");
        } else {
            System.out.println(course + " not found in course list.");
        }
    }

    // Display student info
    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses: " + courses);
        System.out.println("*******************");
    }
}

