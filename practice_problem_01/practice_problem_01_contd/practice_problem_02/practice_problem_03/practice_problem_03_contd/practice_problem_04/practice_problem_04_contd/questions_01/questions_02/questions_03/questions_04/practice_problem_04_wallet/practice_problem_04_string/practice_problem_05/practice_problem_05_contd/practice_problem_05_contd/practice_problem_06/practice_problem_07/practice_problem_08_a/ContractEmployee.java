package practice_problem_08_a;

public class ContractEmployee extends Employee {
    public String projectName;
    public double contractAmount;

    public ContractEmployee(String name, int id, String department, String projectName, double contractAmount) {
        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    public double calculatePay() {
        return contractAmount;
    }

    public static void main(String[] args) {
        ContractEmployee ContractEmployeeObj = new ContractEmployee("Rafi", 12, "IT", "Mobile App", 40000.0);
        System.out.println("Name: " + ContractEmployeeObj.name + ", Project: " + ContractEmployeeObj.projectName + ", Pay: " + ContractEmployeeObj.calculatePay());
    }
}