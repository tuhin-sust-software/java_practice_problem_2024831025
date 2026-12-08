package practice_problem_05_contd;

class Book {
    String title;
    String author;

    Book(String title) {
        this.title = title;
    }

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void showBook() {
        System.out.println("Title: " + title + ", Author: " + author);
    }
}

public class BookTest {
    public static void main(String[] args) {
        Book book1 = new Book("Java Programming");
        Book book2 = new Book("Head First Java", "Kathy Sierra");

        book1.showBook();
        book2.showBook();
    }
}