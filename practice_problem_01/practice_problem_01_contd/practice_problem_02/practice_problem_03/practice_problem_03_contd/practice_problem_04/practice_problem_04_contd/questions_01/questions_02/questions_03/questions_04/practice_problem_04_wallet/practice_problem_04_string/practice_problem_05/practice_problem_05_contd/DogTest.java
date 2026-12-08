package practice_problem_05_contd;

class Dog {
    String name;
    int age;
    String breed;

    Dog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    void bark() {
        System.out.println(name + " is barking: Woof! Woof!");
    }

    void spin() {
        System.out.println(name + " is doing a spin.");
    }

    void run() {
        System.out.println(name + " is running.");
    }
}

public class DogTest {
    public static void main(String[] args) {
        Dog petDog = new Dog("Tommy", 3, "German Shepherd");
        petDog.bark();
        petDog.spin();
        petDog.run();
    }
}