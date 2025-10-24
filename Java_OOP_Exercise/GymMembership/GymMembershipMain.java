package GymMembership;
public class GymMembershipMain {
    public static void main(String[] args) {
        // Create a regular gym membership
        GymMembership basicMember = new GymMembership("Christine Nudo", "Standard", 6);
        basicMember.displayDetails();

        // Create a premium gym membership
        PremiumMembership premiumMember = new PremiumMembership("MIchelle Nudo", 12, true, true);
        premiumMember.displayDetails();
    }
}
