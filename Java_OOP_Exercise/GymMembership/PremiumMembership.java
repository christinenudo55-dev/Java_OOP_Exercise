package GymMembership;
public class PremiumMembership extends GymMembership {
    private boolean hasPersonalTrainer;
    private boolean hasSpaAccess;

    // Constructor
    public PremiumMembership(String memberName, int duration, boolean hasPersonalTrainer, boolean hasSpaAccess) {
        super(memberName, "Premium", duration);
        this.hasPersonalTrainer = hasPersonalTrainer;
        this.hasSpaAccess = hasSpaAccess;
    }

    // Override fee calculation to include premium perks
    @Override
    public double calculateFee() {
        double baseFee = super.calculateFee();
        if (hasPersonalTrainer) {
            baseFee += 1000 * duration; // extra ₱1000/month for trainer
        }
        if (hasSpaAccess) {
            baseFee += 500 * duration; // extra ₱500/month for spa access
        }
        return baseFee;
    }

    // Override display method
    @Override
    public void displayDetails() {
        System.out.println("\n💎 Premium Membership Details:");
        System.out.println("Member Name: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Personal Trainer: " + (hasPersonalTrainer ? "Yes" : "No"));
        System.out.println("Spa Access: " + (hasSpaAccess ? "Yes" : "No"));
        System.out.println("Total Fee: ₱" + calculateFee());
        checkSpecialOffer();
    }
}
