package Employee2;
import java.time.LocalDate;

public class EmployeeMain {
    public static void main(String[] args) {
        // Create Employee objects
        Employee emp1 = new Employee("Christine Nudo", 28000, LocalDate.of(2020, 5, 15));
        Employee emp2 = new Employee("Michelle Nudo", 32000, LocalDate.of(2018, 3, 10));

        // Display employee details
        System.out.println("Employee Details:");
        emp1.displayInfo();
        emp2.displayInfo();

        // Update salary example
        System.out.println("Updating salary...\n");
        emp1.setSalary(30000);
        emp2.setSalary(35000);

        // Display updated info
        System.out.println("Updated Employee Information:");
        emp1.displayInfo();
        emp2.displayInfo();
    }
}

