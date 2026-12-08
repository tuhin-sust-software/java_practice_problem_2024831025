package practice_problem_07;

public class Instructor {
    long ID;
    String Name;
    String Department;
    String Title;

    Instructor(long ID, String Name, String Department, String Title) {
        this.ID = ID;
        this.Name = Name;
        this.Department = Department;
        this.Title = Title;
    }

    void displayInstructor() {
        System.out.println("ID: " + ID + ", Name: " + Name + ", Department: " + Department + ", Title: " + Title);
    }

    public static void main(String[] args) {
        Instructor InstructorObj = new Instructor(101L, "Dr. Hasan", "SWE", "Associate Professor");
        InstructorObj.displayInstructor();
    }
}