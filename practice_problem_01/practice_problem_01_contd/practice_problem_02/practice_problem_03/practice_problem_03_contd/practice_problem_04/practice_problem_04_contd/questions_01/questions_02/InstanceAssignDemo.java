package questions_02;

public class InstanceAssignDemo {
    String lang = "Java";

    void changeLang() {
        lang = "Python";
    }

    public static void main(String[] args) {
        InstanceAssignDemo obj = new InstanceAssignDemo();
        System.out.println("Before: " + obj.lang);
        obj.changeLang();
        System.out.println("After: " + obj.lang);
    }
}