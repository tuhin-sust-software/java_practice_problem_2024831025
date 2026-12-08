package practice_problem_04_contd;

public class ProductFilter {

    // 1. By category
    public static void filterProducts(String category) {
        System.out.println("Searching products in category: " + category);
    }

    // 2. By price range
    public static void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Searching products with price between $" + minPrice + " and $" + maxPrice);
    }

    // 3. By brand (using boolean flag so signature differs from category)
    public static void filterProducts(String brand, boolean isBrand) {
        System.out.println("Searching products of brand: " + brand);
    }

    // 4. By category and price range
    public static void filterProducts(String category, double minPrice, double maxPrice) {
        System.out.println("Searching " + category + " products between $" + minPrice + " and $" + maxPrice);
    }

    // 5. By category, price range, and brand
    public static void filterProducts(String category, double minPrice, double maxPrice, String brand) {
        System.out.println("Searching " + brand + " " + category + " products between $" + minPrice + " and $" + maxPrice);
    }

    public static void main(String[] args) {
        filterProducts("electronics");
        filterProducts(100.0, 500.0);
        filterProducts("Apple", true);
        filterProducts("fashion", 50.0, 200.0);
        filterProducts("electronics", 100.0, 1000.0, "Nike");
    }
}