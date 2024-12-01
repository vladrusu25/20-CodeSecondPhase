package com.example.cleanversion;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    public static class Game {
        private static GraphGenerator GraphGenerator;

        public static void main(String[] args) {
    
            Graph graph1 = new Graph();
            String inputfile ="graph1.txt";
            FileGraphReader.readFromFile(inputfile,graph1);
    
            Graph graph2 = new Graph();
            GraphGenerator.generateGraph(graph2);
    
            System.out.println(graph2.getChromaticNumber());
        }
    }
}