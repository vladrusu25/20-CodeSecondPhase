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


    //Used to determine if the user will select nodes manually or in a generated random order
    public static boolean randomOrderFlag;
    //If we're in generated random order mode, this is used to determine if the user can undo a move
    public static boolean canUndoFlag;

    @Override
    public void start(Stage primaryStage) {



        // Create the title label
        Label titleLabel = new Label("Color the Graph");
        titleLabel.setStyle("-fx-font-size: 40 px; -fx-font-weight: bold;-fx-padding: 50px");

        // Create the instruction label
        Label instructionLabel = new Label("Please select a game mode:");
        instructionLabel.setStyle("-fx-font-size: 22 px;");

        // Create buttons for the game modes
        Button button1 = new Button("To the bitter end\n\n Pick the order\n" +
                "you color the vertices in.\n");

        Button button2 = new Button("Random Order\n\nColor the vertices\n" +
                "in a prefixed randomly\n" +
                "generated order\n" );
        Button button3 = new Button("I changed my mind\n\nSame as “Random\n" +
                "Order”, but you can undo\n" +
                "your last move.\n");

        // Style for buttons (font size and alignment)
        String buttonStyle = "-fx-font-size: 24px; -fx-text-alignment: center; -fx-padding: 10;";

        // Styles and sizes for each button
        button1.setStyle(buttonStyle);
        button1.setPrefSize(400, 1200);

        button2.setStyle(buttonStyle);
        button2.setPrefSize(400, 1200);

        button3.setStyle(buttonStyle);
        button3.setPrefSize(400, 1200);

        // Create HBox to arrange the buttons horizontally
        HBox buttonBox = new HBox(20, button1, button2, button3);
        buttonBox.setAlignment(Pos.CENTER);

        //In game 1, user can pick vertices to color.
        button1.setOnAction(e -> {
            randomOrderFlag=false;
            canUndoFlag=false;
            launchGraphDisplay(primaryStage);
        });

        //In game 2, verices are picked in a randomly generated order.
        button2.setOnAction(e -> {
            randomOrderFlag=true;
            canUndoFlag=false;
            launchGraphDisplay(primaryStage);
        });

        //In game 3, same rules as game 2 apply and the user can undo a move.
        button3.setOnAction(e -> {
            randomOrderFlag=true;
            canUndoFlag=true;
            launchGraphDisplay(primaryStage);
        });

        // Create help button
        Button helpButton = new Button("?");
        helpButton.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        helpButton.setPrefSize(50, 50);

        // Align the help button to the bottom-right corner
        StackPane helpButtonPane = new StackPane(helpButton);
        helpButtonPane.setAlignment(Pos.BOTTOM_RIGHT);
        helpButtonPane.setPrefHeight(815 - 100); // Adjust the vertical spacing

        // Create  VBox to arrange the title, instructions, and buttons vertically
        VBox mainLayout = new VBox(20, titleLabel, instructionLabel, buttonBox, helpButtonPane);
        mainLayout.setAlignment(Pos.CENTER);

        // Set up the scene and its dimensions
        StackPane root = new StackPane(mainLayout);
        Scene scene = new Scene(root, 1530, 815);

        primaryStage.setTitle("Game Mode Selection");
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    //Move from ChooseGameMode screen to GraphDisplay screen
    private void launchGraphDisplay(Stage primaryStage) {
        try {

            StartScreen.getGraphDisplay().start(new Stage()); // Start GraphDisplay on a new stage
            primaryStage.close(); // Close the StartScreen window
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean  getRandomOrderFlag() {
        return randomOrderFlag;
    }

    public static boolean  getCanUndoFlag() {
        return canUndoFlag;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
