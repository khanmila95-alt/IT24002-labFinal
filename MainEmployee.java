class Employee {
    public double calculateSalary() {
        return 0.0; 
    }
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

   
    public double calculateSalary() {
        return monthlySalary; 
}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(double hourlyRate, int hoursWorked) {
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked; 
    }
}

public class MainEmployee {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee(5000);
        Employee e2 = new PartTimeEmployee(20, 100);

        System.out.println("Full-time Employee Salary: " + e1.calculateSalary());
        System.out.println("Part-time Employee Salary: " + e2.calculateSalary());
    }
}
