package com.example.cleanversion;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;


public class GameOverScreen extends Application{

    private VBox mainLayout;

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
        Button returnButton= createCustomButton("Choose new graph");

        //button functions
        exitButton.setOnAction(e -> primaryStage.close());
        returnButton.setOnAction(e -> launchStartScreen(primaryStage));

        //button layout
        VBox buttonLayout = new VBox(30);
        buttonLayout.setAlignment(Pos.TOP_CENTER);
        buttonLayout.getChildren().addAll(exitButton, returnButton);

        //score and time labels
        Label scoreLabel = new Label("Score: "+GraphDisplay.playerScore);
        scoreLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        Label timeLabel = new Label("Time: 00:00");
        timeLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        HBox scoreTimePanel = new HBox(50);  //adding the score and time labels in a hbox
        scoreTimePanel.setAlignment(Pos.CENTER);
        scoreTimePanel.getChildren().addAll(scoreLabel, timeLabel);

        //score time layout
        VBox stLayout = new VBox(50);
        stLayout.setStyle("-fx-padding: 20px;");
        stLayout.setAlignment(Pos.TOP_CENTER);
        stLayout.getChildren().addAll(scoreTimePanel);

        //correct chromatic number
        Label chroNumLabel = new Label("DSatur chromatic number: ");
        chroNumLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        HBox chroPanel = new HBox(50);
        chroPanel.setAlignment(Pos.CENTER);
        chroPanel.getChildren().addAll(chroNumLabel);
        //String inputfile = "./src/main/resources/graph1.txt";
        // Graph graph = new Graph();
        // FileGraphReader(graph,inputfile);

        //screen layout
        mainLayout = new VBox(50);
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.getChildren().addAll(title, stLayout, chroPanel, buttonLayout);

        //setting the scene
        Scene scene = new Scene(mainLayout, 1530, 815);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    //METHODS USED
    //button design
    private Button createCustomButton(String buttonText) {
        Button button = new Button(buttonText);
        button.setPrefSize(1000, 100);
        button.setStyle("-fx-background-color: lightgray; -fx-border-color: darkgray; -fx-border-width: 2; "
                + "-fx-font-size: 20; -fx-font-weight: bold;");
        return button;
    }

    //launching start screen
    private void launchStartScreen(Stage primaryStage) {
        try {
            StartScreen startscreen= new StartScreen();
            startscreen.start(new Stage());
            primaryStage.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        DSatur dsatur= new DSatur();


    }

    public static void main(String[] args) {
        launch(args);
    }
}