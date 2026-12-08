package questions_01;

class DefaultTopLevelClass {
    void show() {
        System.out.println("Default top-level class works inside same package.");
    }
}

public class TopLevelDemo {
    public static void main(String[] args) {
        DefaultTopLevelClass obj = new DefaultTopLevelClass();
        obj.show();
    }
}