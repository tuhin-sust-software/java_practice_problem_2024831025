package practice_problem_06;

public class Librarian {
    public int Id;
    public String Name;

    public void SearchBook(String name) {
        System.out.println("Searching book: " + name);
    }

    public Boolean VerifyMember(int id) {
        System.out.println("Verifying member id: " + id);
        return true;
    }

    public void OrderBooks() {
        System.out.println("Ordering books...");
    }

    public void SellBooks() {
        System.out.println("Selling books...");
    }

    public static void main(String[] args) {
        Librarian LibrarianObj = new Librarian();
        LibrarianObj.Id = 101;
        LibrarianObj.Name = "Karim";
        LibrarianObj.SearchBook("OOP Basics");
        LibrarianObj.VerifyMember(1);
        LibrarianObj.OrderBooks();
        LibrarianObj.SellBooks();
    }
}