package com.example.cleanversion;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ChooseGameMode extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create the title label
        Label titleLabel = new Label("Color the Graph");
        titleLabel.setStyle("-fx-font-size: 40 px; -fx-font-weight: bold;-fx-padding: 50px");

        // Create the instruction label
        Label instructionLabel = new Label("Please select a game mode:");
        instructionLabel.setStyle("-fx-font-size: 22 px;");

        // Create buttons for the game modes
        Button button1 = new Button("To the bitter end\n\nThe player simply has to\n" +
                "colour the graph as quickly\n" +
                "as possible");
        Button button2 = new Button("Random Order\n\nThe computer generates a\n" +
                "random ordering of the\n" +
                "vertices and the player has\n" +
                "to pick the colours of the\n" +
                "vertices in exactly that\n" +
                "order. Once the colour of a\n" +
                "vertex has been chosen, it\n" +
                "cannot be changed again.\n" +
                "The goal for the player is to\n" +
                "use as few colours as\n" +
                "possible. ");
        Button button3 = new Button("I changed my mind\n\nThe same setup as\n" +
                "“Random order”, but the\n" +
                "user can undo colorings.\n" +
                "Colorings may only be\n" +
                "undone in the order in\n" +
                "which they were made, but\n" +
                "they can be undone any\n" +
                "number of times. The goal\n" +
                "for the player is to use as\n" +
                "few colours as possible. ");

        // Style for buttons (font size and alignment)
        String buttonStyle = "-fx-font-size: 24px; -fx-text-alignment: center; -fx-padding: 10;";

        // Apply styles and sizes to buttons
        button1.setStyle(buttonStyle);
        button1.setPrefSize(400, 1200);

        button2.setStyle(buttonStyle);
        button2.setPrefSize(400, 1200);

        button3.setStyle(buttonStyle);
        button3.setPrefSize(400, 1200);

        // Create an HBox to arrange the buttons horizontally
        HBox buttonBox = new HBox(20, button1, button2, button3);
        buttonBox.setAlignment(Pos.CENTER);

        // Create the help button
        Button helpButton = new Button("?");
        helpButton.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        helpButton.setPrefSize(50, 50);

        // Align the help button to the bottom-right corner
        StackPane helpButtonPane = new StackPane(helpButton);
        helpButtonPane.setAlignment(Pos.BOTTOM_RIGHT);
        helpButtonPane.setPrefHeight(815 - 100); // Adjust the vertical spacing

        // Create a VBox to arrange the title, instructions, and buttons vertically
        VBox mainLayout = new VBox(20, titleLabel, instructionLabel, buttonBox, helpButtonPane);
        mainLayout.setAlignment(Pos.CENTER);

        // Set up the scene
        StackPane root = new StackPane(mainLayout);
        Scene scene = new Scene(root, 1530, 815);

        primaryStage.setTitle("Game Mode Selection");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
