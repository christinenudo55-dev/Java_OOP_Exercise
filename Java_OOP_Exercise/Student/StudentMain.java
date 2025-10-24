package Student;
public class StudentMain {
    public static void main(String[] args) {
        // Create student objects
        Student student1 = new Student("Christine Nudo", "12th Grade");
        Student student2 = new Student("Michelle Nudo", "11th Grade");

        // Add courses
        student1.addCourse("Mathematics");
        student1.addCourse("Science");
        student1.addCourse("English");

        student2.addCourse("History");
        student2.addCourse("ICT");

        // Display student info
        System.out.println("\n--- Student Information ---");
        student1.displayInfo();
        student2.displayInfo();

        // Remove a course and show update
        System.out.println("\nRemoving a course...");
        student1.removeCourse("Science");
        student1.displayInfo();
    }
}
