package com.example.cleanversion;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

import java.util.ArrayList;


public class GameOverScreen extends Application{

    private VBox mainLayout;
    private long timePassed;

    public GameOverScreen(long timePassed) {
        this.timePassed = timePassed;  // store the time
    }


    @Override
    public void start(Stage primaryStage) throws Exception {

        //window dimensions
        primaryStage.setWidth(1530);
        primaryStage.setHeight(815);
        primaryStage.setTitle("Game Over");

        Text title = new Text("Game Over!");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 50));

        //exit and return to start screen buttons
        Button exitButton= createCustomButton("Exit");
        Button returnButton= createCustomButton("Return to start");

        //button functions
        exitButton.setOnAction(e -> primaryStage.close());
        returnButton.setOnAction(e -> launchStartScreen(primaryStage));

        //button layout
        VBox buttonLayout = new VBox(30);
        buttonLayout.setAlignment(Pos.TOP_CENTER);
        buttonLayout.getChildren().addAll(exitButton, returnButton);

        //score and time labels
        Label scoreLabel = new Label("Score: 0");
        scoreLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        scoreLabel.textProperty().bind(ScoringSystem.scoreProperty().asString("Score: %d"));

        Label maxScoreLabel = new Label(" / " + GraphDisplay.graph.nodes.size()*100);
        maxScoreLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        HBox scoreBox = new HBox(scoreLabel, maxScoreLabel);

        Label timeLabel = new Label("Time: " + formatTime(timePassed)); //add elapsed time
        timeLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        HBox scoreTimePanel = new HBox(50);  //adding the score and time labels in a hbox
        scoreTimePanel.setAlignment(Pos.CENTER);
        scoreTimePanel.getChildren().addAll(scoreBox, timeLabel);

        //score time layout
        VBox stLayout = new VBox(50);
        stLayout.setStyle("-fx-padding: 20px;");
        stLayout.setAlignment(Pos.TOP_CENTER);
        stLayout.getChildren().addAll(scoreTimePanel);

        //number of used colors
        Label youUsedLabel = new Label("You used: " +GraphDisplay.usedColors.size()+ " colors");
        youUsedLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        //correct chromatic number
        Label chroNumLabel = new Label("Correct chromatic number: "+ GraphDisplay.graph.chromaticNumber);
        chroNumLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        HBox chroPanel = new HBox(50);
        chroPanel.setAlignment(Pos.CENTER);
        chroPanel.getChildren().addAll(youUsedLabel,chroNumLabel);

        //screen layout
        mainLayout = new VBox(50);
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.getChildren().addAll(title, stLayout, chroPanel, buttonLayout);

        //setting the scene
        Scene scene = new Scene(mainLayout, 1530, 815);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    //button design
    private Button createCustomButton(String buttonText) {
        Button button = new Button(buttonText);
        button.setPrefSize(1000, 100);
        button.setStyle("-fx-background-color: lightgray; -fx-border-color: darkgray; -fx-border-width: 2; "
                + "-fx-font-size: 20; -fx-font-weight: bold;");
        return button;
    }

    //formatTime method
    public String formatTime(long timeInMillis) {
        long seconds = (timeInMillis / 1000) % 60;
        long minutes = (timeInMillis / 1000) / 60;

        String secondsDisplay = (seconds < 10) ? "0" + seconds : String.valueOf(seconds);
        String minutesDisplay = (minutes < 10) ? "0" + minutes : String.valueOf(minutes);

        return minutesDisplay + ":" + secondsDisplay;
    }

    //reset everything for the next game and launch startscreen
    private void launchStartScreen(Stage primaryStage) {
        try {
            GraphDisplay.graphPane.getChildren().clear();
            GraphDisplay.graphContentGroup.getChildren().clear();
            GraphDisplay.inputfile="";
            GraphDisplay.graph = new Graph();
            GraphDisplay.selectedNode = null;
            GraphDisplay.edgeLines.clear();
            GraphDisplay.colorList.clear();
            GraphDisplay.usedColors.clear();
            GraphDisplay.running = true;
            //GraphDisplay.scoreLabel.setText("Score: 0");
            ScoringSystem.score.set(0);
            //public static VBox colorPanelRows; // Holds the rows of colors
            GraphDisplay.randomOrderNodes.clear();
            GraphDisplay.currentIndex=0;
            GraphDisplay.statusLabel.setText("Status : ");

            GraphDisplay.forfeitPressed = false;
            GraphDisplay.usedColorsLabel.setText("Used Colors : 0 ");
            StartScreen startScreen = new StartScreen();
            startScreen.start(new Stage());
            primaryStage.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public static void main(String[] args) {
        launch(args);
    }
}
