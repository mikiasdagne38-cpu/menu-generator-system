package frontend;

import backend.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class RestaurantAdminSystemDB extends Application {

    // Current admin restaurant
    private Restaurant currentRestaurant = null;
    private BorderPane mainLayout;
    private StackPane contentArea;
    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;

        mainLayout = new BorderPane();
        mainLayout.setTop(createHeader());

        contentArea = new StackPane();
        mainLayout.setCenter(contentArea);

        showMainMenu();

        Scene scene = new Scene(mainLayout, 1000, 700);
        primaryStage.setTitle("Restaurant System - Database Edition");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createHeader() {
        HBox header = new HBox();
        header.setPadding(new Insets(15));
        header.setStyle("-fx-background-color: #2c3e50;");
        header.setAlignment(Pos.CENTER);

        Label title = new Label("🏪 Restaurants Menu generator System");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold;");

        header.getChildren().add(title);
        return new VBox(header);
    }

    // =================== MAIN MENU ===================
    private void showMainMenu() {
        VBox mainMenu = new VBox(30);
        mainMenu.setPadding(new Insets(50));
        mainMenu.setAlignment(Pos.CENTER);

        Label welcome = new Label(" Restaurants Menu generator System");
        welcome.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        //Label description = new Label("connected");
        //description.setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d;");

        // Restaurant admin buttons
        VBox adminBox = new VBox(15);
        adminBox.setPadding(new Insets(30, 0, 30, 0));

        Label adminLabel = new Label("Restaurant Admin Login:");
        adminLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Button greenAdminBtn = createRestaurantButton("KK Green Admin", "#27ae60");
        Button yellowAdminBtn = createRestaurantButton("KK Yellow Admin", "#f1c40f");
        Button kibneshAdminBtn = createRestaurantButton("Kibnesh Admin", "#e74c3c");

        greenAdminBtn.setOnAction(e -> showAdminLogin("KK_GREEN"));
        yellowAdminBtn.setOnAction(e -> showAdminLogin("KK_YELLOW"));
        kibneshAdminBtn.setOnAction(e -> showAdminLogin("KIBNESH"));

        // Customer view button
        Label customerLabel = new Label("Customer View:");
        customerLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50; -fx-padding: 20 0 0 0;");

        Button customerBtn = createMenuButton("👤 View Today's Menu (Customer)", "#3498db");
        customerBtn.setOnAction(e -> showCustomerMenu());

        adminBox.getChildren().addAll(adminLabel, greenAdminBtn, yellowAdminBtn, kibneshAdminBtn, customerLabel, customerBtn);

        mainMenu.getChildren().addAll(welcome, adminBox);
        //mainMenu.getChildren().addAll(welcome, description, adminBox);
        contentArea.getChildren().setAll(mainMenu);
    }

    private Button createRestaurantButton(String text, String color) {
        Button btn = new Button(text);
        btn.setPrefWidth(350);
        btn.setPrefHeight(60);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                "-fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 10;");

        btn.setOnMouseEntered(e ->
                btn.setStyle("-fx-background-color: " + darkenColor(color) + "; -fx-text-fill: white; " +
                        "-fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 10;")
        );
        btn.setOnMouseExited(e ->
                btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                        "-fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 10;")
        );

        return btn;
    }

    private Button createMenuButton(String text, String color) {
        Button btn = new Button(text);
        btn.setPrefWidth(350);
        btn.setPrefHeight(60);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                "-fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 10;");

        btn.setOnMouseEntered(e ->
                btn.setStyle("-fx-background-color: " + darkenColor(color) + "; -fx-text-fill: white; " +
                        "-fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 10;")
        );
        btn.setOnMouseExited(e ->
                btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                        "-fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 10;")
        );

        return btn;
    }

    private String darkenColor(String color) {
        switch (color) {
            case "#27ae60": return "#229954"; // Darker green
            case "#f1c40f": return "#f39c12"; // Darker yellow
            case "#e74c3c": return "#c0392b"; // Darker red
            case "#3498db": return "#2980b9"; // Darker blue
            default: return color;
        }
    }

    // =================== ADMIN LOGIN ===================
    private void showAdminLogin(String restaurantKey) {
        VBox loginScreen = new VBox(20);
        loginScreen.setPadding(new Insets(40));
        loginScreen.setAlignment(Pos.CENTER);
        loginScreen.setMaxWidth(400);

        String restaurantName = getRestaurantName(restaurantKey);
        String color = getRestaurantColor(restaurantKey);

        Label title = new Label(restaurantName + " Admin Login");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter admin password");
        passwordField.setPrefWidth(300);
        passwordField.setStyle("-fx-font-size: 14px; -fx-padding: 10;");

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);

        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white;");
        loginBtn.setPrefWidth(100);

        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #7f8c8d;");
        backBtn.setOnAction(e -> showMainMenu());

        loginBtn.setOnAction(e -> {
            String password = passwordField.getText();
            if (password == null || password.trim().isEmpty()) {
                showAlert("Error", "Please enter a password");
                return;
            }
System.out.println("DEBUG; password entered "+ password);
            // Check password from database
            Restaurant restaurant = RestaurantDAO.getRestaurantByPassword(password);

            if (restaurant != null && restaurant.getRestaurantKey().equals(restaurantKey)) {
                currentRestaurant = restaurant;
                showAdminDashboard();
            } else {
                showAlert("Login Failed", "Incorrect password for " + restaurantName);
            }
        });

        buttonBox.getChildren().addAll(loginBtn, backBtn);
        loginScreen.getChildren().addAll(title, passwordField, buttonBox);
        contentArea.getChildren().setAll(loginScreen);
    }

    private String getRestaurantName(String key) {
        switch (key) {
            case "KK_GREEN": return "KK Green";
            case "KK_YELLOW": return "KK Yellow";
            case "KIBNESH": return "Kibnesh";
            default: return "Restaurant";
        }
    }

    private String getRestaurantColor(String key) {
        switch (key) {
            case "KK_GREEN": return "#27ae60";
            case "KK_YELLOW": return "#f1c40f";
            case "KIBNESH": return "#e74c3c";
            default: return "#3498db";
        }
    }

    // =================== ADMIN DASHBOARD ===================
    private void showAdminDashboard() {
        VBox dashboard = new VBox(20);
        dashboard.setPadding(new Insets(30));

        String color = getRestaurantColor(currentRestaurant.getRestaurantKey());

        // Header
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);

        VBox infoBox = new VBox(5);
        Label welcome = new Label("Welcome, " + currentRestaurant.getName() + " Admin!");
        welcome.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");

        Label details = new Label("ID: " + currentRestaurant.getId() +
                " | Key: " + currentRestaurant.getRestaurantKey() +
                " | Meal Types: " + (currentRestaurant.isUsesMealTypes() ? "Enabled" : "Disabled"));
        details.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        infoBox.getChildren().addAll(welcome, details);

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        logoutBtn.setOnAction(e -> {
            currentRestaurant = null;
            showMainMenu();
        });

        HBox.setHgrow(infoBox, Priority.ALWAYS);
        header.getChildren().addAll(infoBox, logoutBtn);

        // Stats
        List<backend.MenuItem> items = MenuItemDAO.getMenuItemsForRestaurant(currentRestaurant.getId(), MealType.ANY);

        HBox statsBox = new HBox(20);
        statsBox.setPadding(new Insets(20, 0, 20, 0));

        VBox menuStats = createStatCard("📋", "Menu Items", String.valueOf(items.size()), color);
        VBox restStats = createStatCard("🏪", "Restaurant ID", String.valueOf(currentRestaurant.getId()), "#3498db");
        VBox dbStats = createStatCard("💾", "Database", "Connected", "#2ecc71");

        statsBox.getChildren().addAll(menuStats, restStats, dbStats);

        // Actions
        Label actionsTitle = new Label("Admin Actions");
        actionsTitle.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        GridPane actionsGrid = new GridPane();
        actionsGrid.setHgap(15);
        actionsGrid.setVgap(15);
        actionsGrid.setPadding(new Insets(20, 0, 20, 0));

        Button viewBtn = createActionButton("View Menu", "📋", color);
        Button addBtn = createActionButton("Add Item", "➕", "#2ecc71");
        Button removeBtn = createActionButton("Remove Item", "➖", "#e74c3c");
        Button generateBtn = createActionButton("Generate Menu", "🎲", "#9b59b6");
        Button imageBtn= createActionButton("View image","🖼","#9b59b6");
        imageBtn.setOnAction(e ->showRestaurantImage(currentRestaurant.getRestaurantKey()));

        viewBtn.setOnAction(e -> showMenuItems());
        addBtn.setOnAction(e -> showAddItemDialog());
        removeBtn.setOnAction(e -> showRemoveItemDialog());
        generateBtn.setOnAction(e -> showGenerateMenu());

        actionsGrid.add(viewBtn, 0, 0);
        actionsGrid.add(addBtn, 1, 0);
        actionsGrid.add(removeBtn, 2, 0);
        actionsGrid.add(generateBtn, 1, 1);
        actionsGrid.add(imageBtn,0,1);

        dashboard.getChildren().addAll(header, statsBox, actionsTitle, actionsGrid);
        contentArea.getChildren().setAll(dashboard);
    }

    private VBox createStatCard(String icon, String title, String value, String color) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(180);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                "-fx-border-color: #ddd; -fx-border-width: 1;");

        Label iconLabel = new Label(icon);
        iconLabel.setStyle("-fx-font-size: 24px;");

        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        card.getChildren().addAll(iconLabel, valueLabel, titleLabel);
        return card;
    }

    private Button createActionButton(String text, String icon, String color) {
        Button btn = new Button(icon + " " + text);
        btn.setPrefSize(180, 70);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;");

        btn.setOnMouseEntered(e ->
                btn.setStyle("-fx-background-color: " + darkenColor(color) + "; -fx-text-fill: white; " +
                        "-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;")
        );
        btn.setOnMouseExited(e ->
                btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                        "-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;")
        );

        return btn;
    }

    // =================== MENU ITEMS VIEW ===================
    private void showMenuItems() {
        VBox menuView = new VBox(20);
        menuView.setPadding(new Insets(30));

        Button backBtn = new Button("← Back to Dashboard");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #3498db;");
        backBtn.setOnAction(e -> showAdminDashboard());

        Label title = new Label("📋 Menu Items - " + currentRestaurant.getName());
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Get items from database
        List<backend.MenuItem> items = MenuItemDAO.getMenuItemsForRestaurant(currentRestaurant.getId(), MealType.ANY);

        VBox itemsContainer = new VBox(15);
        itemsContainer.setPadding(new Insets(20));
        itemsContainer.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        if (items.isEmpty()) {
            Label empty = new Label("No menu items found. Add some items!");
            empty.setStyle("-fx-font-size: 16px; -fx-text-fill: #95a5a6;");
            itemsContainer.getChildren().add(empty);
        } else {
            for (backend.MenuItem item : items) {
                HBox itemBox = new HBox(15);
                itemBox.setPadding(new Insets(10));
                itemBox.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 5;");

                Label name = new Label(item.getName());
                name.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-min-width: 200;");

                Label price = new Label(item.getPrice() + " ETB");
                price.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");

                Label mealType = new Label(item.getMealType());
                mealType.setStyle("-fx-text-fill: #3498db; -fx-padding: 3 10; " +
                        "-fx-background-color: #e8f4fc; -fx-background-radius: 10;");

                HBox.setHgrow(name, Priority.ALWAYS);
                itemBox.getChildren().addAll(name, price, mealType);
                itemsContainer.getChildren().add(itemBox);
            }
        }

        Label count = new Label("Total: " + items.size() + " item(s)");
        count.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        menuView.getChildren().addAll(backBtn, title, itemsContainer, count);
        contentArea.getChildren().setAll(menuView);
    }

    // =================== ADD ITEM ===================
    private void showAddItemDialog() {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Add Menu Item");
        dialog.setHeaderText("Add new item to " + currentRestaurant.getName());

        ButtonType addButton = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButton, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 10, 10, 10));

        TextField nameField = new TextField();
        nameField.setPromptText("Item name");

        TextField priceField = new TextField();
        priceField.setPromptText("Price (e.g., 80.00)");

        ComboBox<String> mealTypeCombo = new ComboBox<>();
        mealTypeCombo.getItems().addAll("BREAKFAST", "LUNCH", "DINNER", "ANY");
        mealTypeCombo.setValue("ANY");

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Price (ETB):"), 0, 1);
        grid.add(priceField, 1, 1);
        grid.add(new Label("Meal Type:"), 0, 2);
        grid.add(mealTypeCombo, 1, 2);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButton) {
                try {
                    String name = nameField.getText().trim();
                    double price = Double.parseDouble(priceField.getText().trim());
                    MealType mealType = MealType.valueOf(mealTypeCombo.getValue());

                    if (!name.isEmpty() && price > 0) {
                        // Add to database
                        AdminDAO.addMenuItem(currentRestaurant.getId(), name, price, mealType);
                        showAlert("Success", "Menu item added successfully!");
                    }
                } catch (Exception e) {
                    showAlert("Error", "Please check your inputs.");
                }
            }
            return null;
        });

        dialog.showAndWait();
        showMenuItems(); // Refresh view
    }

    // =================== REMOVE ITEM ===================
    private void showRemoveItemDialog() {
        List<backend.MenuItem> items = MenuItemDAO.getMenuItemsForRestaurant(currentRestaurant.getId(), MealType.ANY);

        if (items.isEmpty()) {
            showAlert("No Items", "There are no menu items to remove.");
            return;
        }

        ChoiceDialog<String> dialog = new ChoiceDialog<>(items.get(0).getName(),
                items.stream().map(backend.MenuItem::getName).toArray(String[]::new));

        dialog.setTitle("Remove Menu Item");
        dialog.setHeaderText("Select item to remove from " + currentRestaurant.getName());
        dialog.setContentText("Item:");

        dialog.showAndWait().ifPresent(itemName -> {
            showAlert("Note", "Remove functionality requires item IDs.\n" +
                    "Would remove: " + itemName);
        });
    }

    // =================== GENERATE MENU ===================
    private void showGenerateMenu() {
        VBox menuView = new VBox(20);
        menuView.setPadding(new Insets(30));

        Button backBtn = new Button("← Back to Dashboard");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #3498db;");
        backBtn.setOnAction(e -> showAdminDashboard());

        // Get current meal
        LocalTime now = LocalTime.now();
        String currentMeal = getCurrentMeal(now);

        Label title = new Label("🍽️ Today's Menu - " + currentMeal);
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label timeLabel = new Label("Current Time: " + now.format(DateTimeFormatter.ofPattern("HH:mm")));
        timeLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d;");

        // Get all restaurants from database
        List<Restaurant> restaurants = RestaurantDAO.getAllRestaurants();

        ScrollPane scrollPane = new ScrollPane();
        VBox restaurantsContainer = new VBox(25);
        restaurantsContainer.setPadding(new Insets(10));

        for (Restaurant restaurant : restaurants) {
            restaurantsContainer.getChildren().add(createRestaurantMenuCard(restaurant, currentMeal));
        }

        scrollPane.setContent(restaurantsContainer);
        scrollPane.setFitToWidth(true);

        menuView.getChildren().addAll(backBtn, title, timeLabel, scrollPane);
        contentArea.getChildren().setAll(menuView);
    }

    private String getCurrentMeal(LocalTime time) {
        if (time.isBefore(LocalTime.of(12, 0))) return "BREAKFAST";
        else if (time.isBefore(LocalTime.of(17, 0))) return "LUNCH";
        else return "DINNER";
    }

    private VBox createRestaurantMenuCard(Restaurant restaurant, String currentMeal) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(20));

        String color = getRestaurantColor(restaurant.getRestaurantKey());

        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                "-fx-border-color: " + color + "; -fx-border-width: 2; -fx-border-radius: 10;");

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);

        Label name = new Label(restaurant.getName());
        name.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");

        Label type = new Label(restaurant.isUsesMealTypes() ? "Meal-based" : "All-day");
        type.setStyle("-fx-font-size: 12px; -fx-text-fill: #95a5a6; -fx-padding: 5 10; " +
                "-fx-background-color: #f8f9fa; -fx-background-radius: 10;");

        HBox.setHgrow(name, Priority.ALWAYS);
        header.getChildren().addAll(name, type);

        // Get items for this restaurant
        MealType filterType = restaurant.isUsesMealTypes() ?
                MealType.valueOf(currentMeal) : MealType.ANY;

        List<backend.MenuItem> items = MenuItemDAO.getMenuItemsForRestaurant(restaurant.getId(), filterType);

        VBox itemsBox = new VBox(10);

        if (items.isEmpty()) {
            Label empty = new Label("No items available for " + currentMeal);
            empty.setStyle("-fx-text-fill: #95a5a6; -fx-font-style: italic;");
            itemsBox.getChildren().add(empty);
        } else {
            for (backend.MenuItem item : items) {
                HBox itemRow = new HBox(10);
                itemRow.setAlignment(Pos.CENTER_LEFT);

                Label itemName = new Label("• " + item.getName());
                itemName.setStyle("-fx-font-size: 16px;");

                Label price = new Label(item.getPrice() + " ETB");
                price.setStyle("-fx-text-fill: #27ae60;");

                if (restaurant.isUsesMealTypes()) {
                    Label mealLabel = new Label(item.getMealType());
                    mealLabel.setStyle("-fx-text-fill: #3498db; -fx-padding: 3 8; " +
                            "-fx-background-color: #e8f4fc; -fx-background-radius: 5;");
                    itemRow.getChildren().addAll(itemName, price, mealLabel);
                } else {
                    itemRow.getChildren().addAll(itemName, price);
                }

                HBox.setHgrow(itemName, Priority.ALWAYS);
                itemsBox.getChildren().add(itemRow);
            }
        }

        card.getChildren().addAll(header, new Separator(), itemsBox);
        return card;
    }

    // =================== CUSTOMER VIEW ===================
    private void showCustomerMenu() {
        VBox menuView = new VBox(20);
        menuView.setPadding(new Insets(30));

        Button backBtn = new Button("← Back to Main Menu");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #3498db;");
        backBtn.setOnAction(e -> showMainMenu());

        // Get current meal
        LocalTime now = LocalTime.now();
        String currentMeal = getCurrentMeal(now);

        Label title = new Label("🍽️ Today's Menu - " + currentMeal);
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label timeLabel = new Label("Current Time: " + now.format(DateTimeFormatter.ofPattern("HH:mm")));
        timeLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d;");

        // Get all restaurants from database
        List<Restaurant> restaurants = RestaurantDAO.getAllRestaurants();

        ScrollPane scrollPane = new ScrollPane();
        VBox restaurantsContainer = new VBox(25);
        restaurantsContainer.setPadding(new Insets(10));

        for (Restaurant restaurant : restaurants) {
            restaurantsContainer.getChildren().add(createRestaurantMenuCard(restaurant, currentMeal));
        }

        scrollPane.setContent(restaurantsContainer);
        scrollPane.setFitToWidth(true);

        menuView.getChildren().addAll(backBtn, title, timeLabel, scrollPane);
        contentArea.getChildren().setAll(menuView);
    } // Same as generate menu but for customers


    // =================== ALERT ===================
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void showRestaurantImage(String restaurantKey){
        String imageName;
        if (restaurantKey.equals("kk_GREEN")){
            imageName="KK_green.jpg";
        } else if (restaurantKey.equals("KK_YELLOW")) {
            imageName="KK_yellow.jpg";
        } else if (restaurantKey.equals("KIBNESH")) {
            imageName="Kibnesh.jpg";
        }
        else {
            return;
        }
        try {
            Image image = new Image(getClass().getResourceAsStream("/" + imageName));
            ImageView imageView = new ImageView(image);
            imageView.setPreserveRatio(true);
            imageView.setFitHeight(300);
            Dialog<Void> dialog = new Dialog<>();
            dialog.setTitle("Restaurant Image");
            dialog.setHeaderText(getRestaurantName(restaurantKey));
            VBox content = new VBox(10, imageView);
            content.setPadding(new Insets(10));
            content.setAlignment(Pos.CENTER);
            dialog.getDialogPane().setContent(content);
            dialog.getDialogPane().getButtonTypes().add(ButtonType.OK);
            dialog.showAndWait();
        }catch (Exception e){
            System.out.println("Could not load image " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}