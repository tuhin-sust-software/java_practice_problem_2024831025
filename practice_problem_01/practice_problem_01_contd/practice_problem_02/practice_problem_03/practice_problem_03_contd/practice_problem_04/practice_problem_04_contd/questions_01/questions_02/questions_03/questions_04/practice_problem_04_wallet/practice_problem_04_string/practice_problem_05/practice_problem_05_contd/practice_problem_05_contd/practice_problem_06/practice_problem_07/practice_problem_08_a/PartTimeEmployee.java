package practice_problem_08_a;

public class PartTimeEmployee extends Employee {
    public double hourlyRate;
    public int hoursWorked;

    public PartTimeEmployee(String name, int id, String department, double hourlyRate, int hoursWorked) {
        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }

    public static void main(String[] args) {
        PartTimeEmployee PartTimeEmployeeObj = new PartTimeEmployee("Nabil", 11, "Support", 200.0, 35);
        System.out.println("Name: " + PartTimeEmployeeObj.name + ", Pay: " + PartTimeEmployeeObj.calculatePay());
    }
}