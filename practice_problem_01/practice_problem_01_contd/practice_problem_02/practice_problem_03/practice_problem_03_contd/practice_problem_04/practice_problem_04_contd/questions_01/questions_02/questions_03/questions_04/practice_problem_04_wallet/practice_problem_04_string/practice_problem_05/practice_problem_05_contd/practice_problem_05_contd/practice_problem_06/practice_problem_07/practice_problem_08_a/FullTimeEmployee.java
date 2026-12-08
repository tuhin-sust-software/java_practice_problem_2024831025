package practice_problem_08_a;

public class FullTimeEmployee extends Employee {
    public double fixedSalary;

    public FullTimeEmployee(String name, int id, String department, double fixedSalary) {
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    public double calculatePay() {
        return fixedSalary;
    }

    public static void main(String[] args) {
        FullTimeEmployee FullTimeEmployeeObj = new FullTimeEmployee("Tuhin", 10, "Software", 55000.0);
        System.out.println("Name: " + FullTimeEmployeeObj.name + ", Pay: " + FullTimeEmployeeObj.calculatePay());
    }
}