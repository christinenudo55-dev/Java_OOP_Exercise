package School;
import java.util.ArrayList;

public class School {
    // Attributes
    private ArrayList<String> students;
    private ArrayList<String> teachers;
    private ArrayList<String> classes;

    // Constructor
    public School() {
        students = new ArrayList<>();
        teachers = new ArrayList<>();
        classes = new ArrayList<>();
    }

    // --- STUDENT METHODS ---
    public void addStudent(String studentName) {
        students.add(studentName);
        System.out.println(studentName + " has been added as a student.");
    }

    public void removeStudent(String studentName) {
        if (students.remove(studentName)) {
            System.out.println(studentName + " has been removed from the student list.");
        } else {
            System.out.println(studentName + " not found in the student list.");
        }
    }

    // --- TEACHER METHODS ---
    public void addTeacher(String teacherName) {
        teachers.add(teacherName);
        System.out.println(teacherName + " has been added as a teacher.");
    }

    public void removeTeacher(String teacherName) {
        if (teachers.remove(teacherName)) {
            System.out.println(teacherName + " has been removed from the teacher list.");
        } else {
            System.out.println(teacherName + " not found in the teacher list.");
        }
    }

    // --- CLASS METHODS ---
    public void createClass(String className) {
        classes.add(className);
        System.out.println("Class \"" + className + "\" has been created.");
    }

    // --- DISPLAY METHODS ---
    public void displaySchoolInfo() {
        System.out.println("\n--- School Information ---");

        System.out.println("\nStudents:");
        if (students.isEmpty()) {
            System.out.println("No students enrolled.");
        } else {
            for (String s : students) {
                System.out.println("- " + s);
            }
        }

        System.out.println("\nTeachers:");
        if (teachers.isEmpty()) {
            System.out.println("No teachers assigned.");
        } else {
            for (String t : teachers) {
                System.out.println("- " + t);
            }
        }

        System.out.println("\nClasses:");
        if (classes.isEmpty()) {
            System.out.println("No classes created.");
        } else {
            for (String c : classes) {
                System.out.println("- " + c);
            }
        }

        System.out.println("----------------------------");
    }
}

