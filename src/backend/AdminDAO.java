package backend;//organizing this file in to the backend folder. this help preventing naming conflict with other parts of the code

import java.sql.Connection;//import class from java sql package for data base connection
import java.sql.PreparedStatement;//importing classes from java sql for executing sql statement with parameter
//this class contains methods for admin operation on database
public class AdminDAO {
//method to add new menu items
    //parameters; restaurant id, item name, price, and meal type
    public static void addMenuItem(int restaurantId, String name, double price, MealType mealType) {
        String insertMenuItem = "INSERT INTO menu_items (name, meal_type) VALUES (?, ?)";
        String insertRestaurantItem = "INSERT INTO restaurant_menu_items (restaurant_id, menu_item_id, price, is_available) VALUES (?, LAST_INSERT_ID(), ?, TRUE)";
//try with resources automaticaly closes the connection when it is done
        try (Connection conn = DatabaseConnection.getConnection()) {
//nested trywith resources automatically closes both preparedtatement
            try (PreparedStatement stmt1 = conn.prepareStatement(insertMenuItem);
                 PreparedStatement stmt2 = conn.prepareStatement(insertRestaurantItem)) {
//set parameters for the first sql statement (menu item)
                stmt1.setString(1, name);// first ? become name
                stmt1.setString(2, mealType.name());// second? become meal type as a string
                stmt1.executeUpdate();//execute the insert int menu item
//set parameter for the second sql statement
                stmt2.setInt(1, restaurantId);//first? becomes restaurant id
                stmt2.setDouble(2, price);//second ? becomes price
                stmt2.executeUpdate();// execute the insert into restaurant menu item
            }
//print message enu item added successfully
            System.out.println("Menu item added successfully.");

        } catch (Exception e) {
            //if any error occurs print stacktrace
            e.printStackTrace();
        }
    }
//methode to remove the menu item from a restaurant
    //parameters; restaurant id and menu items
    public static void removeMenuItem(int restaurantId, int menuItemId) {
        //sql query to delete the link between restaurant and menu item
        String sql = "DELETE FROM restaurant_menu_items WHERE restaurant_id = ? AND menu_item_id = ?";
        //try with resourses automatically closes connecion and prepare statement
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
//set parameters for the sql statement
            stmt.setInt(1, restaurantId);//first? becomes restaurant id
            stmt.setInt(2, menuItemId);//second ? becomes menu item id
            //execute the delate and get number of rows affected
            int rows = stmt.executeUpdate();
            //print how many items were removed
            System.out.println(rows + " item(s) removed.");

        } catch (Exception e) {
            //if any erro occurs print stack
            e.printStackTrace();
        }
    }
    //method to update menu item price and availability
    public static void updateMenuItem(int restaurantId, int menuItemId, double newPrice, boolean available) {
        //sql quiry to update price and availability
        String sql = "UPDATE restaurant_menu_items SET price = ?, is_available = ? WHERE restaurant_id = ? AND menu_item_id = ?";
        //try eith resource authomatically closes connection and preparedstatement
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
//set parameters for the sql statement
            stmt.setDouble(1, newPrice);//first? becomes new price
            stmt.setBoolean(2, available);//second? becomes availablity status
            stmt.setInt(3, restaurantId);//third? become menu item id
            stmt.setInt(4, menuItemId);//fourth? becomes menu item id
            //execute the update and get number of rows affected
            int rows = stmt.executeUpdate();
            //print how many items updated
            System.out.println(rows + " item(s) updated.");

        } catch (Exception e) {
            //if any error occure print the stack tace
            e.printStackTrace();
        }
    }
}
