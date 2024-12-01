package com.example.cleanversion;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.stage.Stage;

public class NewFileWithLayout extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Set the size of the window
        double appHeight = 815;
        double appWidth = 1530;
        primaryStage.setWidth(1530);  // 1500px width
        primaryStage.setHeight(815);  // 800px height
        primaryStage.setTitle("Custom Layout Example");

        // Set padding for the entire window (25px for left, right, bottom, and 75px for top)
        StackPane root = new StackPane();
        root.setStyle("-fx-padding: 90px 40px 40px 40px;"); // top-right-bottom-left padding

        // Create a VBox to contain the panels
        HBox layout = new HBox(20); // 20px gap between left and right panel
        layout.setStyle("-fx-background-color: white;");  // Set background color to white

        // Left panel
        VBox leftPanel = new VBox();
        leftPanel.setPrefSize(300, 685);
        leftPanel.setStyle("-fx-background-color: lightgray;");

        // Right panel
        VBox rightPanel = new VBox();
        rightPanel.setPrefSize(1130, 685);
        rightPanel.setStyle("-fx-background-color: lightgray;");

        // Add the left and right panels to the layout
        layout.getChildren().addAll(leftPanel, rightPanel);

        // Add the layout to the root pane
        root.getChildren().add(layout);

        // Create the scene and set it on the stage
        Scene scene = new Scene(root, appWidth, appHeight, Color.WHITE);  // White background for the app
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
