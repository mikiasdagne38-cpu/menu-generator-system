package backend;

import java.util.List;

public class RestaurantMenu {

    private Restaurant restaurant;
    private List<MenuItem> items;

    public RestaurantMenu(Restaurant restaurant, List<MenuItem> items) {
        this.restaurant = restaurant;
        this.items = items;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public List<MenuItem> getItems() {
        return items;
    }
}
