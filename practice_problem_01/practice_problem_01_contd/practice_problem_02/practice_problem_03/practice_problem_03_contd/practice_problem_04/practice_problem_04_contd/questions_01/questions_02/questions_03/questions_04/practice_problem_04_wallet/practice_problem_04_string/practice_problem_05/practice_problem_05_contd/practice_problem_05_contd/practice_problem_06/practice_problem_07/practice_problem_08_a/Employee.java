package practice_problem_08_a;

public class Employee {
    public String name;
    public int id;
    public String department;

    public Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    public double calculatePay() {
        return 0.0;
    }

    public static void main(String[] args) {
        Employee EmployeeObj = new Employee("General Staff", 1, "Admin");
        System.out.println("Name: " + EmployeeObj.name + ", Pay: " + EmployeeObj.calculatePay());
    }
}