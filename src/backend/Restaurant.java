package backend;

public class Restaurant {

    private int id;
    private String name;
    private String restaurantKey;
    private boolean usesMealTypes;

    public Restaurant(int id, String name, String restaurantKey, boolean usesMealTypes) {
        this.id = id;
        this.name = name;
        this.restaurantKey = restaurantKey;
        this.usesMealTypes = usesMealTypes;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRestaurantKey() {
        return restaurantKey;
    }

    public boolean isUsesMealTypes() {
        return usesMealTypes;
    }
}
