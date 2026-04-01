package assignment4;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PropertyAppFX extends Application {

    private TextField nameField;
    private TextField cityField;
    private TextField rentField;
    private TextField ownerField;

    private TextArea output;

    private ManagementCompany company;

    @Override
    public void start(Stage stage) {

        company = new ManagementCompany("Monkey Inc.", "MKY-001");

        nameField = new TextField();
        cityField = new TextField();
        rentField = new TextField();
        ownerField = new TextField();

        
        double labelWidth = 120;

        Label nameLabel = new Label("Property Name:");
        nameLabel.setPrefWidth(labelWidth);

        Label cityLabel = new Label("City:");
        cityLabel.setPrefWidth(labelWidth);

        Label rentLabel = new Label("Rent:");
        rentLabel.setPrefWidth(labelWidth);

        Label ownerLabel = new Label("Owner:");
        ownerLabel.setPrefWidth(labelWidth);

        // Rows
        HBox nameRow = new HBox(10, nameLabel, nameField);
        HBox cityRow = new HBox(10, cityLabel, cityField);
        HBox rentRow = new HBox(10, rentLabel, rentField);
        HBox ownerRow = new HBox(10, ownerLabel, ownerField);

        VBox inputBox = new VBox(10, nameRow, cityRow, rentRow, ownerRow);

        // Buttons
        Button addButton = new Button("Add Property");
        Button showButton = new Button("Show All Properties");
        Button totalButton = new Button("Show Total Rent");

        HBox buttonRow = new HBox(10, addButton, showButton, totalButton);

        // Output
        output = new TextArea();
        output.setPrefHeight(150);

        // Actions
        addButton.setOnAction(e -> {
            String name = nameField.getText();
            String city = cityField.getText();
            double rent = Double.parseDouble(rentField.getText());
            String owner = ownerField.getText();

            Property p = new Property(name, city, rent, owner);
            company.addProperty(p);

            output.setText("Property added");
        });

        showButton.setOnAction(e -> {
            output.setText(company.toString());
        });

        totalButton.setOnAction(e -> {
            output.setText("Total Rent: " + company.totalRent());
        });

        // Layout
        VBox root = new VBox(15, inputBox, buttonRow, output);

        Scene scene = new Scene(root, 500, 300);

        stage.setTitle("Property App");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
    	
        launch(args);
    }
}