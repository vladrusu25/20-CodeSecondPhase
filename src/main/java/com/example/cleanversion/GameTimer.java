package com.example.cleanversion;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class GameTimer extends Application {

    private long startTime;
    private boolean running = true;
    private Text timerBox;
    private AnimationTimer timer;
    private long timePassed = 0;

    @Override
    public void start(Stage primaryStage) {
        //Set up timer, dimentions and label
        timerBox = new Text(formatTime(0));

        VBox root = new VBox(10, timerBox);

        Scene scene = new Scene(root, 300, 150);
        primaryStage.setScene(scene);
        primaryStage.setTitle("time");
        primaryStage.show();

        startTimer();
    }

    public void startTimer() {
        startTime = System.currentTimeMillis();
        running = true;
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (running) {
                    timePassed = System.currentTimeMillis() - startTime;
                    timerBox.setText(formatTime(timePassed));
                }
            }
        };
        timer.start();
    }

    public String formatTime(long timeInMillis) {

        String secondsDisplay;
        String minutesDisplay;

        long seconds = (timeInMillis / 1000) % 60;
        long minutes = (timeInMillis / 1000) / 60;

        // displaying it in a "00:00" format
        if (seconds < 10) {
            secondsDisplay = "0" + seconds;
        }else{
            secondsDisplay = String.valueOf(seconds);
        }
        if (minutes < 10) {
            minutesDisplay = "0" + minutes;
        }else{
            minutesDisplay = String.valueOf(minutes);
        }
        return minutesDisplay + ":" + secondsDisplay;
    }
    public void setTimerBox(Text timerBox) {
        this.timerBox = timerBox;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
