package questions_04;

public class ExecutionOrderDemo {
    static {
        System.out.println("1. Static initializer block");
    }

    {
        System.out.println("2. Instance initializer block");
    }

    ExecutionOrderDemo() {
        System.out.println("3. Constructor");
    }

    public static void main(String[] args) {
        System.out.println("Main method started");
        ExecutionOrderDemo obj1 = new ExecutionOrderDemo();
        ExecutionOrderDemo obj2 = new ExecutionOrderDemo();
    }
}