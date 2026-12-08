package practice_problem_08_b;

public class FineDiningRestaurant extends Restaurant {
    FineDiningRestaurant(String name) {
        super(name);
    }

    int estimateDeliveryTime() {
        return 60;
    }

    public static void main(String[] args) {
        FineDiningRestaurant FineDiningRestaurantObj = new FineDiningRestaurant("Royal Dining");
        System.out.println("Delivery Time: " + FineDiningRestaurantObj.estimateDeliveryTime() + " mins");
        System.out.println("Total Bill: " + FineDiningRestaurantObj.calculateTotalBill(400.0));
    }
}