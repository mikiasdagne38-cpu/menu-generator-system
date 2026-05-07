package backend;

import java.util.List;

public class DailyMenuGenerator {

    /**
     * Generates today's menu for all restaurants based on the meal type.
     * If a restaurant ignores meal types, all items are shown.
     */
    public static void generateMenu(MealType mealType) {

        // Get all restaurants
        List<Restaurant> restaurants = RestaurantDAO.getAllRestaurants();

        if (restaurants.isEmpty()) {
            System.out.println("No restaurants found.");
            return;
        }

        for (Restaurant restaurant : restaurants) {
            System.out.println("\n===== " + restaurant.getName() + " =====");

            // Use MealType.ANY if restaurant ignores meal types
            MealType filterType = restaurant.isUsesMealTypes() ? mealType : MealType.ANY;

            List<MenuItem> menuItems = MenuItemDAO.getMenuItemsForRestaurant(
                    restaurant.getId(), filterType
            );

            if (menuItems.isEmpty()) {
                System.out.println("No menu items available.");
            } else {
                for (MenuItem item : menuItems) {
                    System.out.println(item.getName() + " - " + item.getPrice() + " Birr");
                }
            }
        }
    }
}
