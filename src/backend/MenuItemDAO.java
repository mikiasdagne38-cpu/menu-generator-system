package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MenuItemDAO {

    public static Restaurant getRestaurantById(int id) {
        String sql = "SELECT id, name, restaurant_key, uses_meal_types FROM restaurants WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Restaurant(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("restaurant_key"),
                            rs.getBoolean("uses_meal_types")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // no restaurant found
    }


    public static List<MenuItem> getMenuItemsForRestaurant(int restaurantId, MealType mealType) {
        List<MenuItem> menuItems = new ArrayList<>();
        String sql = "SELECT mi.id, mi.name, mi.meal_type, rmi.price " +
                "FROM menu_items mi " +
                "JOIN restaurant_menu_items rmi ON mi.id = rmi.menu_item_id " +
                "WHERE rmi.restaurant_id = ? AND rmi.is_available = TRUE";

        if (mealType != MealType.ANY) {
            sql += " AND mi.meal_type = ?";
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, restaurantId);
            if (mealType != MealType.ANY) {
                stmt.setString(2, mealType.name());
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    menuItems.add(new MenuItem(
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getString("meal_type")
                    ));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return menuItems;
    }
}
