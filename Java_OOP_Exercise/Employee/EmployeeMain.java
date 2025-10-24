package Employee;
public class EmployeeMain {
    public static void main(String[] args) {
        // Create Employee objects
        Employee emp1 = new Employee("Christine Nudo", "Nurse", 25000);
        Employee emp2 = new Employee("Michelle Nudo", "IT Support", 30000);

        // Display initial info
        System.out.println("Initial Employee Information:");
        emp1.displayInfo();
        emp2.displayInfo();

        // Increase salary
        System.out.println("Updating salaries...\n");
        emp1.increaseSalary(10); // 5% increase
        emp2.increaseSalary(15); // 10% increase

        // Display updated info
        System.out.println("\nUpdated Employee Information:");
        emp1.displayInfo();
        emp2.displayInfo();
    }
}