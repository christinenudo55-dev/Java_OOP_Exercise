package School;
public class SchoolMain {
    public static void main(String[] args) {
        // Create a School object
        School school = new School();

        // Add students
        school.addStudent("Christine Nudo");
        school.addStudent("Ron Miguel Adlawan");
        school.addStudent("Michelle Nudo");

        // Add teachers
        school.addTeacher("Mr. Santos");
        school.addTeacher("Ms. Dela Cruz");

        // Create classes
        school.createClass("Mathematics");
        school.createClass("Science");
        school.createClass("English");

        // Display initial school information
        school.displaySchoolInfo();

        // Remove a student and a teacher
        System.out.println("\nUpdating school lists...");
        school.removeStudent("Ron Miguel Adlawan");
        school.removeTeacher("Mr. Santos");

        // Display updated school information
        school.displaySchoolInfo();
    }
}
