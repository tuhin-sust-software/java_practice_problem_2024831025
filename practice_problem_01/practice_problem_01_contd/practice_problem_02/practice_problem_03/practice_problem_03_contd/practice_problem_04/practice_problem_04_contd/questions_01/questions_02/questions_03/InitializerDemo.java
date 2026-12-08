package questions_03;

public class InitializerDemo {
    int x;

    static {
        System.out.println("Static block runs when class loads.");
    }

    {
        x = 10;
        System.out.println("Instance block runs before constructor.");
    }

    InitializerDemo() {
        System.out.println("Constructor runs after instance block. x = " + x);
    }

    public static void main(String[] args) {
        new InitializerDemo();
    }
}