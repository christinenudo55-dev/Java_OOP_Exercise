package Employee2;
import java.time.LocalDate;
import java.time.Period;

public class Employee {
    // Attributes
    private String name;
    private double salary;
    private LocalDate hireDate;

    // Constructor
    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    // Method to calculate years of service
    public int calculateYearsOfService() {
        LocalDate currentDate = LocalDate.now();
        if (hireDate != null && !hireDate.isAfter(currentDate)) {
            return Period.between(hireDate, currentDate).getYears();
        } else {
            return 0;
        }
    }

    // Display employee information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: ₱" + String.format("%.2f", salary));
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Years of Service: " + calculateYearsOfService());
        System.out.println("-------------------------------------");
    }
}
