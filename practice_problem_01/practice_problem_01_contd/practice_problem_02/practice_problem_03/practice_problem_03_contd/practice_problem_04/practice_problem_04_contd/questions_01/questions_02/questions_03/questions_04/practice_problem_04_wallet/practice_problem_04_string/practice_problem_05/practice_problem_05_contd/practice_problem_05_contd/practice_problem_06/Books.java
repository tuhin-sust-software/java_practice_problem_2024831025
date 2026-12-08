package practice_problem_06;

public class Books {
    public int BookId;
    public String BookName;
    public String BookAuthor;
    public String YearofPub;
    public float Price;
    public String Status;

    public void AddNewBooks() {
        System.out.println("New book added: " + BookName);
    }

    public void DeleteBooks() {
        System.out.println("Book deleted: " + BookName);
    }

    public void DisplayBookDetails() {
        System.out.println("BookId: " + BookId + ", BookName: " + BookName + ", BookAuthor: " + BookAuthor + ", YearofPub: " + YearofPub + ", Price: " + Price + ", Status: " + Status);
    }

    public void InquiryBook() {
        System.out.println("Book status: " + Status);
    }

    public static void main(String[] args) {
        Books BooksObj = new Books();
        BooksObj.BookId = 1;
        BooksObj.BookName = "OOP Basics";
        BooksObj.BookAuthor = "Tuhin";
        BooksObj.YearofPub = "2026";
        BooksObj.Price = 350.0f;
        BooksObj.Status = "Available";
        BooksObj.AddNewBooks();
        BooksObj.DisplayBookDetails();
        BooksObj.InquiryBook();
    }
}