package Course;
public class OnlineCourse extends Course {
    private String platform;
    private int duration; // in weeks

    // Constructor
    public OnlineCourse(String courseName, String instructor, int credits, String platform, int duration) {
        super(courseName, instructor, credits);
        this.platform = platform;
        this.duration = duration;
    }

    // Method to check certificate eligibility
    public boolean isEligibleForCertificate() {
        return duration >= 4; // Eligible if duration is 4 weeks or more
    }

    // Override displayCourseDetails to include platform and duration
    @Override
    public void displayCourseDetails() {
        System.out.println("\n💻 Online Course Details:");
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Credits: " + credits);
        System.out.println("Platform: " + platform);
        System.out.println("Duration: " + duration + " weeks");

        if (isEligibleForCertificate()) {
            System.out.println("🎉 Eligible for Certificate!");
        } else {
            System.out.println("⚠️ Not eligible for Certificate (minimum 4 weeks required).");
        }
    }
}

