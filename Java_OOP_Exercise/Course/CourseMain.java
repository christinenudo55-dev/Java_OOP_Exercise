package Course;
public class CourseMain {
    public static void main(String[] args) {
        // Create a regular Course object
        Course course1 = new Course("Object-Oriented Programming", "Prof. Diangca", 3);
        course1.displayCourseDetails();

        // Create an OnlineCourse object
        OnlineCourse onlineCourse1 = new OnlineCourse("Java Fundamentals", "Maam Pedrosa", 4, "Coursera", 6);
        onlineCourse1.displayCourseDetails();

        // Another OnlineCourse that’s too short for a certificate
        OnlineCourse onlineCourse2 = new OnlineCourse("Elective 2", "Mr. Perez", 2, "Udemy", 2);
        onlineCourse2.displayCourseDetails();
    }
}
