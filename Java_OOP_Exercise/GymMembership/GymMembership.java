package GymMembership;
public class GymMembership {
    protected String memberName;
    protected String membershipType; // e.g., Basic, Standard, etc.
    protected int duration; // in months

    // Constructor
    public GymMembership(String memberName, String membershipType, int duration) {
        this.memberName = memberName;
        this.membershipType = membershipType;
        this.duration = duration;
    }

    // Method to calculate membership fees
    public double calculateFee() {
        double monthlyRate;

        switch (membershipType.toLowerCase()) {
            case "basic":
                monthlyRate = 500;
                break;
            case "standard":
                monthlyRate = 800;
                break;
            default:
                monthlyRate = 1000;
                break;
        }

        return monthlyRate * duration;
    }

    // Method to check for special offers
    public void checkSpecialOffer() {
        if (duration >= 12) {
            System.out.println("🎁 Special Offer: You get 1 free month for a 12-month plan!");
        } else {
            System.out.println("No special offers available for short-term memberships.");
        }
    }

    // Display membership details
    public void displayDetails() {
        System.out.println("\n🏋️‍♂️ Gym Membership Details:");
        System.out.println("Member Name: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Total Fee: ₱" + calculateFee());
        checkSpecialOffer();
    }
}
