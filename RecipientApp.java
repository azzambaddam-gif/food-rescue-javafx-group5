import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.HashMap;
import java.util.Map;

public class RecipientApp extends Application {

    // Sample data (no database in this prototype)
    private final Recipient recipient =
            new Recipient("U001", "Aisyah", "aisyah@student.example", "2312345");
    private int nextTransaction = 1;
    // Remembers which food each transaction is for
    private final Map<Transaction, String> foodNames = new HashMap<>();

    private final ListView<FoodListing> foodList = new ListView<>();
    private final ListView<Transaction> requestList = new ListView<>();
    private final Label message = new Label("Select a food item, then click Request Food.");

    public RecipientApp() {
        foodList.getItems().addAll(
                new FoodListing("F001", "Nasi Lemak", 5, "KICT Lobby", "2:00 PM"),
                new FoodListing("F002", "Chicken Sandwich", 2, "Library Entrance", "4:00 PM"),
                new FoodListing("F003", "Fruit Cup", 1, "Student Centre", "5:30 PM"));
    }

    public java.util.List<FoodListing> getListings() {
        return foodList.getItems();
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Food Rescue System");
        stage.setScene(new Scene(createView(), 560, 520));
        stage.show();
    }

    public VBox createView() {
        foodList.setPrefHeight(130);
        requestList.setPrefHeight(130);
        requestList.setPlaceholder(new Label("No requests yet."));

        requestList.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Transaction t, boolean empty) {
                super.updateItem(t, empty);
                setText(empty || t == null ? null
                        : t.getTransactionId() + "  -  " + foodNames.get(t) + "  -  " + t.getStatus());
            }
        });

        Label title = new Label("Food Rescue System - Recipient");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button requestButton = new Button("Request Food");
        requestButton.setOnAction(e -> handleRequest());

        Button collectButton = new Button("Confirm Collection");
        collectButton.setOnAction(e -> handleCollect());

        VBox root = new VBox(10,
                title,
                new Label(recipient.toString()),
                new Label("Available Food"), foodList, requestButton,
                new Label("My Requests"), requestList, collectButton,
                message);
        root.setPadding(new Insets(20));
        return root;
    }

    private void handleRequest() {
        FoodListing selected = foodList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            message.setText("Please select a food item first.");
            return;
        }
        try {
            recipient.requestFood(selected);   // GUI calls the logic class
            String id = String.format("T%03d", nextTransaction++);
            Transaction transaction = new Transaction(id, "Pending");
            foodNames.put(transaction, selected.getFoodName());
            requestList.getItems().add(transaction);
            foodList.refresh();                // show the new quantity
            message.setText("Request " + id + " made for " + selected.getFoodName() + ".");
        } catch (IllegalStateException ex) {
            message.setText(ex.getMessage());
        }
    }

    private void handleCollect() {
        Transaction selected = requestList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            message.setText("Please select one of your requests first.");
        } else if (selected.getStatus().equals("Collected")) {
            message.setText(selected.getTransactionId() + " was already collected.");
        } else {
            selected.confirmCollection();
            requestList.refresh();
            message.setText(selected.getTransactionId() + " (" + foodNames.get(selected) + ") collected.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
