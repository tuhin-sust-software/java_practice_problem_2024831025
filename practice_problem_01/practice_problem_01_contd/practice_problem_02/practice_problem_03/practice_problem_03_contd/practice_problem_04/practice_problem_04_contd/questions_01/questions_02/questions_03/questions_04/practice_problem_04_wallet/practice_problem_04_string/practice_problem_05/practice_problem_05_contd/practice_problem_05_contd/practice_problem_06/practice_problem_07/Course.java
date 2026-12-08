package practice_problem_07;

public class Course {
    long ID;
    String Syllabus;
    String Title;
    int Credits;
    String Prerequisite;

    Course(long ID, String Syllabus, String Title, int Credits, String Prerequisite) {
        this.ID = ID;
        this.Syllabus = Syllabus;
        this.Title = Title;
        this.Credits = Credits;
        this.Prerequisite = Prerequisite;
    }

    void displayCourse() {
        System.out.println("ID: " + ID + ", Title: " + Title + ", Credits: " + Credits + ", Prerequisite: " + Prerequisite + ", Syllabus: " + Syllabus);
    }

    public static void main(String[] args) {
        Course CourseObj = new Course(201L, "OOP Concepts", "Object Oriented Programming", 3, "Structured Programming");
        CourseObj.displayCourse();
    }
}