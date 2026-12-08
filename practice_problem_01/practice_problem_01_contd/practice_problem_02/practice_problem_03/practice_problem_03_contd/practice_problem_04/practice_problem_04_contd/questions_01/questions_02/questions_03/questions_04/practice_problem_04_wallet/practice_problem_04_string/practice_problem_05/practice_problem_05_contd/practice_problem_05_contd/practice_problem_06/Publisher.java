package practice_problem_06;

public class Publisher {
    public int Id;
    public String Name;
    public String Adress;
    public int PhoneNo;

    public void AddPub() {
        System.out.println("Publisher added: " + Name);
    }

    public void ModifyPub() {
        System.out.println("Publisher modified: " + Name);
    }

    public void DeletePub() {
        System.out.println("Publisher deleted: " + Name);
    }

    public void OrderStatus() {
        System.out.println("Checking order status for: " + Name);
    }

    public static void main(String[] args) {
        Publisher PublisherObj = new Publisher();
        PublisherObj.Id = 201;
        PublisherObj.Name = "Sylhet Books";
        PublisherObj.Adress = "Sylhet";
        PublisherObj.PhoneNo = 1711111111;
        PublisherObj.AddPub();
        PublisherObj.ModifyPub();
        PublisherObj.OrderStatus();
    }
}