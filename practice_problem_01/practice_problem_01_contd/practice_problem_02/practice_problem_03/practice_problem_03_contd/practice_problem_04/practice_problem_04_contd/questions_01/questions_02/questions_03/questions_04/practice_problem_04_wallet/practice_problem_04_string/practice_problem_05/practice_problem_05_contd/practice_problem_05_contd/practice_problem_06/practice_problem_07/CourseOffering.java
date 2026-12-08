package practice_problem_07;

public class CourseOffering {
    long StudentID;
    long InstructorID;
    long CourseID;
    String Time;
    int SectionNo;
    int RoomId;
    int Year;
    String Semester;

    CourseOffering(long StudentID, long InstructorID, long CourseID, String Time, int SectionNo, int RoomId, int Year, String Semester) {
        this.StudentID = StudentID;
        this.InstructorID = InstructorID;
        this.CourseID = CourseID;
        this.Time = Time;
        this.SectionNo = SectionNo;
        this.RoomId = RoomId;
        this.Year = Year;
        this.Semester = Semester;
    }

    void displayOffering() {
        System.out.println("StudentID: " + StudentID + ", InstructorID: " + InstructorID + ", CourseID: " + CourseID + ", Time: " + Time + ", SectionNo: " + SectionNo + ", RoomId: " + RoomId + ", Year: " + Year + ", Semester: " + Semester);
    }

    public static void main(String[] args) {
        CourseOffering CourseOfferingObj = new CourseOffering(2023831001L, 101L, 201L, "11:00 AM", 1, 302, 2026, "FA");
        CourseOfferingObj.displayOffering();
    }
}