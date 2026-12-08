package practice_problem_06;

public class User {
    public int UserID;
    public String UserName;
    public String UserAddress;
    public int PhoneNo;

    public void ReturnBooks() {
        System.out.println(UserName + " returned books.");
    }

    public int PayFine(String Dt) {
        System.out.println(UserName + " paid fine on " + Dt);
        return 0;
    }

    public void AddNewUser() {
        System.out.println("User added: " + UserName);
    }

    public void DeleteUser() {
        System.out.println("User deleted: " + UserName);
    }

    public void UpdateDetails() {
        System.out.println("User details updated: " + UserName);
    }

    public void BookPurchase() {
        System.out.println(UserName + " purchased a book.");
    }

    public static void main(String[] args) {
        User UserObj = new User();
        UserObj.UserID = 301;
        UserObj.UserName = "Rahim";
        UserObj.UserAddress = "Sylhet";
        UserObj.PhoneNo = 1811111111;
        UserObj.AddNewUser();
        UserObj.BookPurchase();
        UserObj.ReturnBooks();
        UserObj.PayFine("2026-12-08");
    }
}