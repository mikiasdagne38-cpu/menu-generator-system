package backend;

import java.util.List;
import java.util.Scanner;
import java.io.InputStream;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== DAILY MENU APPLICATION =====");
            System.out.println("1. Admin login");
            System.out.println("2. Generate Today's Menu");
            System.out.println("3. Test image loading");
            System.out.print("4. exit ");
            System.out.print("Select");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    adminLogin();
                    break;
                case 2:
                    generateMenu();
                    break;
                case 3:
                    testImageLoading();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Admin login (per-restaurant password)
    private static void adminLogin() {
        System.out.print("Enter admin password: ");
        String inputPassword = scanner.nextLine();

        Restaurant restaurant = RestaurantDAO.getRestaurantByPassword(inputPassword);

        if (restaurant != null) {
            System.out.println("\n✅ Access granted for: " + restaurant.getName());

            // DEBUG LINE - Add this
            System.out.println("DEBUG: Calling showRestaurantImageStatus for: " + restaurant.getName());

            System.out.println("\n📸 Loading restaurant image...");
            showRestaurantImageStatus(restaurant.getName());

            System.out.print("\nPress Enter to continue to admin menu...");
            scanner.nextLine();

            adminMenu(restaurant);
        } else {
            System.out.println("❌ Incorrect password. Access denied.");
        }
    }

    // Admin operations (restaurant-specific)
    private static void adminMenu(Restaurant restaurant) {
        while (true) {
            System.out.println("\n===== ADMIN MENU: " + restaurant.getName() + " =====");
            System.out.println("1. View today's menu");
            System.out.println("2. Add menu item");
            System.out.println("3. Remove menu item");
            System.out.println("4. Update menu item");
            System.out.println("5. Back to main menu");
            System.out.print("Select: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    List<MenuItem> items = MenuItemDAO.getMenuItemsForRestaurant(restaurant.getId(), MealType.ANY);
                    if (items.isEmpty()) {
                        System.out.println("No menu items found.");
                    } else {
                        for (MenuItem item : items) {
                            System.out.println(item);
                        }
                    }
                    break;

                case 2:
                    addMenuItem(restaurant);
                    break;

                case 3:
                    removeMenuItem(restaurant);
                    break;

                case 4:
                    updateMenuItem(restaurant);
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // Add menu item
    private static void addMenuItem(Restaurant restaurant) {
        System.out.print("Enter food name: ");
        String name = scanner.nextLine();

        System.out.print("Enter price: ");
        double price = getDoubleInput();

        System.out.print("Enter meal type (BREAKFAST, LUNCH, DINNER, ANY): ");
        MealType mealType = MealType.valueOf(scanner.nextLine().toUpperCase());

        AdminDAO.addMenuItem(restaurant.getId(), name, price, mealType);
    }

    // Remove menu item
    private static void removeMenuItem(Restaurant restaurant) {
        System.out.print("Enter menu item ID to remove: ");
        int menuItemId = getIntInput();
        AdminDAO.removeMenuItem(restaurant.getId(), menuItemId);
    }
//private static void displayEmbeddedImage(String restaurantName) {
//        try {
//            String imagePath;
//
//            if (restaurantName.contains("KK Green")) {
//                imagePath = "/images/kk_green.jpg";
//            } else if (restaurantName.contains("KK Yellow")) {
//                imagePath = "/images/kk_yellow.jpg";
//            } else if (restaurantName.contains("Kibnesh")) {
//                imagePath = "/images/kibnesh.jpg";
//            } else {
//                System.out.println("No image available for: " + restaurantName);
//                return;
//            }
//
//            // Load image from resources (embedded in JAR)
//            InputStream inputStream = Main.class.getResourceAsStream(imagePath);
//
//            if (inputStream != null) {
//                BufferedImage image = ImageIO.read(inputStream);
//                inputStream.close();
//
//                System.out.println("\nImage loaded successfully!");
//                System.out.println("Restaurant: " + restaurantName);
//                System.out.println("Image Size: " + image.getWidth() + "x" + image.getHeight());
//                System.out.println("Image is now embedded in the application.");
//
//            } else {
//                System.out.println("\n Image not found in resources: " + imagePath);
//                System.out.println("Make sure the image is in src/resources/images/ folder.");
//            }
//
//        } catch (Exception e) {
//            System.out.println("Error loading image: " + e.getMessage());
//        }
//  }
    // Update menu item
    private static void updateMenuItem(Restaurant restaurant) {
        System.out.print("Enter menu item ID to update: ");
        int menuItemId = getIntInput();

        System.out.print("Enter new price: ");
        double price = getDoubleInput();

        System.out.print("Is item available? (true/false): ");
        boolean available = Boolean.parseBoolean(scanner.nextLine());

        AdminDAO.updateMenuItem(restaurant.getId(), menuItemId, price, available);
    }

    // Generate menu for all restaurants
    private static void generateMenu() {
        System.out.print("Enter meal type to generate (BREAKFAST, LUNCH, DINNER): ");
        MealType mealType = MealType.valueOf(scanner.nextLine().toUpperCase());

        DailyMenuGenerator.generateMenu(mealType);
    }

    // Safe integer input
    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    // Safe double input
    private static double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (Exception e) {
            return 0;
        }
    }
    private static void testImageLoading() {
        System.out.println("\n🔍 TESTING IMAGE LOADING");
        System.out.println("=========================");
        String[] images = {"KK_green.jpg", "KK_yellow.jpg", "Kibnesh.jpg"};

        for (String imageName : images) {
            System.out.print("\nChecking: " + imageName + " ... ");

            // Try to load the image
            InputStream is = Main.class.getResourceAsStream("/" + imageName);

            if (is != null) {
                System.out.println("✅ FOUND!");
                try { is.close(); } catch (Exception e) {}
            } else {
                System.out.println("❌ NOT FOUND");
            }
        }

        System.out.println("\n=========================");
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
    private static void showRestaurantImageStatus(String restaurantName) {
        String imageFile;

        if (restaurantName.toLowerCase().contains("green")) {
            imageFile = "KK_green.jpg";
        } else if (restaurantName.toLowerCase().contains("yellow")) {
            imageFile = "KK_yellow.jpg";
        } else if (restaurantName.toLowerCase().contains("kibnesh")) {
            imageFile = "Kibnesh.jpg";
        } else {
            System.out.println("no specific image is found for " + restaurantName);
            return;
        }
System.out.println("looking for image: " + imageFile);
        String[] possiblePaths = {
                "/" + imageFile, imageFile, "src/"+ imageFile};
        boolean found = false;
        for (String path : possiblePaths){
        InputStream is = Main.class.getResourceAsStream(path);

        if (is != null) {
            System.out.println("   ✅ Image found at: " + path);
            System.out.println("   📁 successfully Embedded in application");
            try {
                is.close();
            } catch (Exception e) {
            }
            found = true;
            break;
        }}
        if(!found){
            System.out.println("image not found in any location");
            System.out.println("image should be in src/folder");
        }
    }
}
