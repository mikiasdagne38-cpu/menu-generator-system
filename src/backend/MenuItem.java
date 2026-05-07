package backend;

public class MenuItem {

    private String name;
    private double price;
    private String mealType;
    private String restaurantKey;

    // DAO constructor (no restaurantKey needed)
    public MenuItem(String name, double price, String mealType) {
        this.name = name;
        this.price = price;
        this.mealType = mealType;
        this.restaurantKey = null;
    }

    // Full constructor
    public MenuItem(String name, double price, String mealType, String restaurantKey) {
        this.name = name;
        this.price = price;
        this.mealType = mealType;
        this.restaurantKey = restaurantKey;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getMealType() {
        return mealType;
    }

    public String getRestaurantKey() {
        return restaurantKey;
    }

    @Override
    public String toString() {
        return name + " - " + price + " (" + mealType + ")";
    }
}
