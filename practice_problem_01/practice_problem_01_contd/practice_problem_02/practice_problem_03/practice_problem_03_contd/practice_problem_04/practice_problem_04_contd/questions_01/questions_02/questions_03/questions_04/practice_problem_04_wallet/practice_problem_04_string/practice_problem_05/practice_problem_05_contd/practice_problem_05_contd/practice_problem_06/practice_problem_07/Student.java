package practice_problem_07;

public class Student {
    long ID;
    String Name;
    String Program;

    Student(long ID, String Name, String Program) {
        this.ID = ID;
        this.Name = Name;
        this.Program = Program;
    }

    void displayStudent() {
        System.out.println("ID: " + ID + ", Name: " + Name + ", Program: " + Program);
    }

    public static void main(String[] args) {
        Student StudentObj = new Student(2023831001L, "Tuhin", "SWE");
        StudentObj.displayStudent();
    }
}