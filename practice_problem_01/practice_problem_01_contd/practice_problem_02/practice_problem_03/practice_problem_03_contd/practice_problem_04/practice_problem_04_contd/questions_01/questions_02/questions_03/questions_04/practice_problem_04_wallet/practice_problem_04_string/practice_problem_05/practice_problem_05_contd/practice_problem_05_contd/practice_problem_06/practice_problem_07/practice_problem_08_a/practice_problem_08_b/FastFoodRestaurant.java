package practice_problem_08_b;

public class FastFoodRestaurant extends Restaurant {
    FastFoodRestaurant(String name) {
        super(name);
    }

    int estimateDeliveryTime() {
        return 20;
    }

    double calculateTotalBill(double foodPrice) {
        double tax = foodPrice * 0.15;
        return foodPrice + tax;
    }

    public static void main(String[] args) {
        FastFoodRestaurant FastFoodRestaurantObj = new FastFoodRestaurant("Burger Hub");
        System.out.println("Delivery Time: " + FastFoodRestaurantObj.estimateDeliveryTime() + " mins");
        System.out.println("Total Bill: " + FastFoodRestaurantObj.calculateTotalBill(400.0));
    }
}