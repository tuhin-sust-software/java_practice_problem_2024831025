package practice_problem_08_b;

public class Restaurant {
    String name;

    Restaurant(String name) {
        this.name = name;
    }

    int estimateDeliveryTime() {
        return 40;
    }

    double calculateTotalBill(double foodPrice) {
        double tax = foodPrice * 0.10;
        return foodPrice + tax;
    }

    public static void main(String[] args) {
        Restaurant RestaurantObj = new Restaurant("Standard Diner");
        System.out.println("Delivery Time: " + RestaurantObj.estimateDeliveryTime() + " mins");
        System.out.println("Total Bill: " + RestaurantObj.calculateTotalBill(400.0));
    }
}