package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RestaurantDAO {

    public static List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        String sql = "SELECT id, name, restaurant_key, uses_meal_types FROM restaurants";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                restaurants.add(new Restaurant(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("restaurant_key"),
                        rs.getBoolean("uses_meal_types")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return restaurants;
    }

    public static Restaurant getRestaurantByPassword(String password) {
        String sql = "SELECT id, name, restaurant_key, uses_meal_types FROM restaurants WHERE admin_password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, password);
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
        return null; // no match
    }
}
