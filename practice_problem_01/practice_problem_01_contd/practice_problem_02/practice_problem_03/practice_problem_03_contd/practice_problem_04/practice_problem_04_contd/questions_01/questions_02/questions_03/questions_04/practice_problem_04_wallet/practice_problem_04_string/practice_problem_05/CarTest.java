package practice_problem_05;

class Car {
    String owner;
    String brand;
    String serialNumber;
    int fuel;
    boolean isRunning;

    Car(String owner, String brand, String serialNumber, int fuel) {
        this.owner = owner;
        this.brand = brand;
        this.serialNumber = serialNumber;
        this.fuel = fuel;
        this.isRunning = false;
    }

    void start() {
        if (fuel > 0) {
            isRunning = true;
            System.out.println(brand + " started.");
        } else {
            System.out.println("No fuel to start " + brand);
        }
    }

    void stop() {
        isRunning = false;
        System.out.println(brand + " stopped.");
    }

    void checkFuel() {
        System.out.println("Fuel level: " + fuel);
    }
}

public class CarTest {
    public static void main(String[] args) {
        Car myCar = new Car("Tuhin", "Toyota", "SN-101", 25);
        myCar.checkFuel();
        myCar.start();
        myCar.stop();
    }
}