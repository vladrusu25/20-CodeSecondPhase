package com.example.cleanversion;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;

public class StartScreen extends Application {

    private String inputfile; // Variable to store the selected file name
    private VBox mainLayout;  // Main layout to manipulate dynamically
    private VBox dialogLayout; // Separate VBox for dialogs

    @Override
    public void start(Stage primaryStage) {
        // Set the window dimensions
        primaryStage.setWidth(1530);
        primaryStage.setHeight(815);
        primaryStage.setTitle("Color the Graph");

        // Title Text
        Text title = new Text("Color the Graph");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 50));

        // Create Buttons
        Button selectGraphFileButton = createCustomButton("Select Graph File");
        Button generateRandomGraphButton = createCustomButton("Generate Random Graph");
        Button quitButton = createCustomButton("Quit");

        // Add functionality to buttons
        selectGraphFileButton.setOnAction(e -> showFileSelectionDialog(primaryStage));
        generateRandomGraphButton.setOnAction(e -> showRandomGraphDialog(primaryStage));
        quitButton.setOnAction(e -> primaryStage.close());

        // Add buttons to layout
        VBox buttonLayout = new VBox(30);
        buttonLayout.setAlignment(Pos.CENTER);
        buttonLayout.getChildren().addAll(selectGraphFileButton, generateRandomGraphButton, quitButton);

        // Create main layout and dialog layout
        mainLayout = new VBox(50);
        mainLayout.setAlignment(Pos.TOP_CENTER);
        dialogLayout = new VBox(20);
        dialogLayout.setAlignment(Pos.CENTER);
        mainLayout.getChildren().addAll(title, buttonLayout, dialogLayout);

        // Set the scene
        Scene scene = new Scene(mainLayout, 1530, 815);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Button createCustomButton(String buttonText) {
        Button button = new Button(buttonText);
        button.setPrefSize(1000, 100);
        button.setStyle("-fx-background-color: lightgray; -fx-border-color: darkgray; -fx-border-width: 2; "
                + "-fx-font-size: 20; -fx-font-weight: bold;");
        return button;
    }

    private void showFileSelectionDialog(Stage primaryStage) {
        // Clear any existing dialog
        dialogLayout.getChildren().clear();

        // Path to the resources directory
        String resourcesPath = "./src/main/resources/";

        // Create a ComboBox to display the files
        ComboBox<String> fileDropdown = new ComboBox<>();
        fileDropdown.setPrefWidth(600);
        fileDropdown.setPromptText("Select a file");

        // Populate the ComboBox with .txt files from the directory
        File directory = new File(resourcesPath);
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().endsWith(".txt")) {
                    fileDropdown.getItems().add(file.getName());
                }
            }
        }

        // Button to confirm file selection
        Button confirmButton = new Button("Confirm");
        confirmButton.setOnAction(e -> {
            String selectedFile = fileDropdown.getValue();
            if (selectedFile != null) {
                inputfile = resourcesPath + selectedFile;
                System.out.println("Selected file: " + inputfile);
                launchGraphDisplay(primaryStage); // Launch the second application
            }
        });

        // Add the dropdown and confirm button to the dialog layout
        dialogLayout.getChildren().addAll(fileDropdown, confirmButton);
    }

    private void showRandomGraphDialog(Stage primaryStage) {
        // Clear any existing dialog
        dialogLayout.getChildren().clear();

        // Create TextFields for number of vertices and edges
        TextField verticesField = new TextField();
        verticesField.setPromptText("Number of vertices");
        verticesField.setPrefWidth(300);  // Set width to 200px
        verticesField.setMaxWidth(300);
        verticesField.setPrefHeight(30);  // Set height to 30px
        verticesField.setAlignment(Pos.CENTER);  // Center text in the field

        TextField edgesField = new TextField();
        edgesField.setPromptText("Number of edges");
        edgesField.setPrefWidth(300);  // Set width to 200px
        edgesField.setMaxWidth(300);
        edgesField.setPrefHeight(30);  // Set height to 30px
        edgesField.setAlignment(Pos.CENTER);  // Center text in the field

        // Create a Label to display error messages
        Label errorMessageLabel = new Label();
        errorMessageLabel.setStyle("-fx-text-fill: red; -fx-font-size: 14px;");

        Button generateButton = new Button("Generate");
        generateButton.setOnAction(e -> {
            try {
                int numVertices = Integer.parseInt(verticesField.getText());
                int numEdges = Integer.parseInt(edgesField.getText());

                // Check if the number of edges              is valid based on the number of vertices
                if (numEdges < numVertices - 1) {
                    errorMessageLabel.setText("The number of edges cannot be smaller than n - 1.");
                } else if (numEdges > (numVertices * (numVertices - 1)) / 2) {
                    errorMessageLabel.setText("The number of edges cannot be greater than n(n - 1)/2.");
                } else {
                    // If valid, generate the graph
                    Graph newGraph = GraphGenerator.generateGraph(numVertices, numEdges);

                    // Launch the GraphDisplay with the random graph
                    GraphDisplay graphDisplay = new GraphDisplay(false,false);
                    graphDisplay.setGraph(newGraph);
                    graphDisplay.start(new Stage());  // Start GraphDisplay on a new stage

                    // Close the StartScreen window once GraphDisplay is opened
                    primaryStage.close(); // Close the StartScreen window
                }
            } catch (NumberFormatException ex) {
                errorMessageLabel.setText("Invalid input. Please enter valid integers.");
            }
        });

        // Add the input fields, button, and error message to the dialog layout
        dialogLayout.getChildren().addAll(verticesField, edgesField, generateButton, errorMessageLabel);
    }


    private void launchGraphDisplay(Stage primaryStage) {
        try {
            // Ensure the input file is passed correctly
            GraphDisplay.setGraphFromFile(inputfile);
            Graph graph = new Graph();
            // Create a new instance of GraphDisplay and set it on the stage
            GraphDisplay graphDisplay = new GraphDisplay(false ,false);
            FileGraphReader.readFromFile(graphDisplay.inputfile, graph);
            graphDisplay.setGraph(graph);
            graphDisplay.start(new Stage()); // Start GraphDisplay on a new stage

            // Close the StartScreen window once GraphDisplay is opened
            primaryStage.close(); // Close the StartScreen window
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
