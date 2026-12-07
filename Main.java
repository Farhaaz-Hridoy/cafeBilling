import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {
    private MenuManager menuManager = new MenuManager();
    private OrderProcessor orderProcessor = new OrderProcessor();
    private BillCalculator billCalculator = new BillCalculator();
    private FileHandler fileHandler = new FileHandler();

    private ObservableList<MenuItem> observableMenu = FXCollections.observableArrayList();
    private ObservableList<OrderItem> observableCart = FXCollections.observableArrayList();
    private Label totalLabel = new Label("Total: $0.00");

    @Override
    public void start(Stage primaryStage) {
        // 1. Load saved menu from file (or add default items if first run)
        try {
            menuManager.setMenuList(fileHandler.loadMenu());
            if (menuManager.getMenuList().isEmpty()) {
                menuManager.addMenuItem(new FoodItem("Chicken Burger", 5.00));
                menuManager.addMenuItem(new FoodItem("French Fries", 2.50));
                menuManager.addMenuItem(new DrinkItem("Iced Coffee", 3.00));
                fileHandler.saveMenu(menuManager.getMenuList());
            }
            observableMenu.setAll(menuManager.getMenuList());
        } catch (InvalidOrderException e) {
            showAlert("Startup Error", e.getMessage());
        }

        // 2. Left Panel: Menu List + Add New Menu Item Form
        ListView<MenuItem> menuListView = new ListView<>(observableMenu);

        TextField newNameField = new TextField();
        newNameField.setPromptText("Item Name");

        TextField newPriceField = new TextField();
        newPriceField.setPromptText("Price");

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("FOOD", "DRINK");
        typeBox.setValue("FOOD");

        Button addMenuBtn = new Button("Add to Menu");
        addMenuBtn.setOnAction(e -> {
            try {
                String name = newNameField.getText();
                double price = Double.parseDouble(newPriceField.getText());
                MenuItem item = typeBox.getValue().equals("FOOD")
                        ? new FoodItem(name, price)
                        : new DrinkItem(name, price);

                menuManager.addMenuItem(item);
                fileHandler.saveMenu(menuManager.getMenuList());
                observableMenu.setAll(menuManager.getMenuList());

                newNameField.clear();
                newPriceField.clear();
            } catch (NumberFormatException ex) {
                showAlert("Input Error", "Please enter a valid number for price.");
            } catch (InvalidOrderException ex) {
                showAlert("Menu Error", ex.getMessage());
            }
        });

        VBox leftBox = new VBox(8, new Label("Cafeteria Menu"), menuListView,
                new Label("Add New Item:"), newNameField, newPriceField, typeBox, addMenuBtn);
        leftBox.setPadding(new Insets(10));

        // 3. Center Controls: Quantity & Add to Cart
        TextField qtyField = new TextField("1");
        qtyField.setMaxWidth(60);

        Button addToCartBtn = new Button("Add to Order ->");
        addToCartBtn.setOnAction(e -> {
            try {
                MenuItem selected = menuListView.getSelectionModel().getSelectedItem();
                int qty = Integer.parseInt(qtyField.getText());
                orderProcessor.addToCart(selected, qty);
                observableCart.setAll(orderProcessor.getCart());
                updateTotalLabel(false);
            } catch (NumberFormatException ex) {
                showAlert("Input Error", "Quantity must be a whole number.");
            } catch (InvalidOrderException ex) {
                showAlert("Order Error", ex.getMessage());
            }
        });

        VBox centerBox = new VBox(10, new Label("Qty:"), qtyField, addToCartBtn);
        centerBox.setPadding(new Insets(10));

        // 4. Right Panel: Customer Cart & Checkout
        ListView<OrderItem> cartListView = new ListView<>(observableCart);

        TextField customerField = new TextField();
        customerField.setPromptText("Customer Name");

        CheckBox studentCheck = new CheckBox("Student (10% Discount)");
        studentCheck.setOnAction(e -> updateTotalLabel(studentCheck.isSelected()));

        Button checkoutBtn = new Button("Checkout & Save Receipt");
        checkoutBtn.setOnAction(e -> {
            try {
                String custName = customerField.getText().trim().isEmpty() ? "Walk-in" : customerField.getText();
                Customer customer = new Customer(custName, studentCheck.isSelected());

                String receipt = orderProcessor.generateReceipt(customer, billCalculator);
                fileHandler.saveReceipt(receipt);

                showAlert("Order Complete", receipt);
                orderProcessor.clearCart();
                observableCart.clear();
                customerField.clear();
                totalLabel.setText("Total: $0.00");
            } catch (InvalidOrderException ex) {
                showAlert("Checkout Error", ex.getMessage());
            }
        });

        VBox rightBox = new VBox(8, new Label("Current Order"), cartListView,
                customerField, studentCheck, totalLabel, checkoutBtn);
        rightBox.setPadding(new Insets(10));

        // 5. Main Layout
        HBox root = new HBox(10, leftBox, centerBox, rightBox);
        Scene scene = new Scene(root, 780, 480);
        primaryStage.setTitle("Campus Cafeteria Billing System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void updateTotalLabel(boolean isStudent) {
        Customer temp = new Customer("Temp", isStudent);
        double total = billCalculator.calculateFinalTotal(orderProcessor.getCart(), temp);
        totalLabel.setText("Total: $" + String.format("%.2f", total));
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}