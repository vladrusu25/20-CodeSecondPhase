package com.example.cleanversion;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Consumer;
import javafx.scene.layout.VBox;




public class GraphDisplay extends Application {

    public static String inputfile;
    public static Graph graph;
    public static Node selectedNode = null; // Track the currently selected node
    private VBox colorPanel;
    public static ArrayList<Line> edgeLines = new ArrayList<>(); // Track edges as lines
    public static ArrayList<Color> colorList = new ArrayList<>(); // List to hold all colors
    public static ArrayList<Color> usedColors = new ArrayList<>();//List to hold used colors
    static PossibleColors possibleColors = new PossibleColors();//Class containing 50 distinct colors
    public static Pane graphPane = new Pane();
    public static Group graphContentGroup = new Group();
    public static VBox colorPanelRows; // Holds the rows of colors
    static ArrayList<Integer> randomOrderNodes = new ArrayList<>();//The randomly generated order for games 2/3
    public static int currentIndex=0;//Index for the currently selected node in the randomly generated order.
    public static Label statusLabel = new Label("Status : ");
    private long startTime;
    static boolean running = true;//Used for timer
    private Text timerBoxText;
    private static AnimationTimer timer;
    public static long timePassed = 0;
    public static boolean forfeitPressed = false;
    public static Label usedColorsLabel = new Label("Used Colors : 0 ");
    public static int playerScore =0;


    @Override
    public void start(Stage primaryStage) {
        graph.chromaticNumber = DSatur.Desatur(graph);//Determine chromatic number with DSatur class
        System.out.println(graph.chromaticNumber);

        primaryStage.setOnCloseRequest(e -> {
            Stage startScreenStage = (Stage) primaryStage.getOwner();
            if (startScreenStage != null) {
                startScreenStage.close(); // Close the StartScreen window
            }
        });

        // Set the fixed size and title of the window
        double appWidth = 1530;  // 1500px width
        double appHeight = 815;  // 800px height
        primaryStage.setWidth(appWidth);
        primaryStage.setHeight(appHeight);
        primaryStage.setTitle("Graph Display with Edge Coloring");

        // Create a Pane for graph display
        colorPanelRows = new VBox(10); // Initialize the VBox for color rows
        //ColorPanel.addDefaultColorsToPanel(colorPanelRows, graphPane); // Add default colors

        //Set the fixed size and style for the pane
        graphPane.setStyle("-fx-border-color: black; -fx-background-color: white;");
        graphPane.setPrefWidth(1130); // 1130px width
        graphPane.setPrefHeight(685); // 685px height

        // Layout the graph nodes and edges
        if (graph != null && graph.nodes != null && graph.edges != null) {
            ForceDirectedLayout.applyForceDirectedLayout(graph.nodes, graph.edges);
            GraphLayoutHelper.centerGraph(graph.nodes, graphPane.getPrefWidth(), graphPane.getPrefHeight());

            // Display edges as lines
            for (ColEdge edge : graph.edges) {
                Node node1 = graph.nodes.get(edge.u);
                Node node2 = graph.nodes.get(edge.v);
                Line line = new Line(node1.x, node1.y, node2.x, node2.y);
                line.setStroke(Color.BLACK);
                graphContentGroup.getChildren().add(line); // Add to the graph content group

                // Add the line to the edgeLines list
                edgeLines.add(line);
            }


            //Display nodes as gray colored circles.
            for (Node node : graph.nodes) {
                Circle circle = new Circle(node.x, node.y, 10, Color.LIGHTGRAY);
                circle.setStroke(Color.BLACK);

                // Store the circle in the node for potential future reference
                node.circle = circle;

                //If we're in game mode 1, allow user to select node by clicking on it.
                if(ChooseGameMode.getRandomOrderFlag()==false){
                    circle.setOnMouseClicked(e -> {
                        if (selectedNode != null) {
                            //System.out.println("deselected node" + selectedNode.id);
                            HandleNodeActions.deselectNode(selectedNode,graphPane); // Deselect the previously selected node
                        }
                        //Store the selected node, highlight its outline in green
                        //and use highlightEdges method to highlight the edges connecting it to
                        //its neighbors with their color.
                        selectedNode = node;
                        //System.out.println("selected node" + node.id);
                        HandleEdgeActions.highlightEdges(node, graphPane);
                        selectedNode.circle.setStroke(Color.MEDIUMSEAGREEN);
                        selectedNode.circle.setStrokeWidth(3);  // Highlight the selected node
                        // Now the user can color the node with handleColorChange method.
                    });
                }
                //Allow user to drag the nodes.

                // Variable to store the offset from the mouse position when dragging starts
                final double[] offset = new double[2];

                // When the mouse is pressed on the circle, record the initial position
                circle.setOnMousePressed(event -> {
                    // Calculate the offset between the mouse position and circle position
                    offset[0] = node.x - event.getSceneX();
                    offset[1] = node.y - event.getSceneY();
                });

                // When the mouse is dragged, update the circle's position
                circle.setOnMouseDragged(event -> {
                    // Update the circle's center based on mouse drag
                    node.x = event.getSceneX() + offset[0];
                    node.y = event.getSceneY() + offset[1];

                    // Move the circle accordingly
                    circle.setCenterX(node.x);
                    circle.setCenterY(node.y);

                });

                // Add the circle to the graph content group
                graphContentGroup.getChildren().add(circle);

                //graphContentGroup.getChildren().add(circle);
            }
            graphPane.getChildren().add(graphContentGroup);
//// Add the graph content group to the main pane
//            graphPane.getChildren().add(graphContentGroup);
        } else {
            System.err.println("Graph or its components (nodes/edges) are null!");
        }

        // Add the graph content group to the pane


        // Create the color panel on the left
        colorPanel = ColorPanel.createColorPanel(graphPane);


        if (ChooseGameMode.getRandomOrderFlag() == true) {
            //If we're in game mode 3
            if(ChooseGameMode.getCanUndoFlag()==true) {
                //Create Undo button
                Button undoButton = new Button("Undo");
                undoButton.setStyle("-fx-background-color: blue; -fx-text-fill: white; -fx-font-weight: bold;-fx-padding: 10");
                //If undo button is clicked, use the UndoMove method.
                undoButton.setOnAction(e -> {
                    HandleNodeActions.UndoMove(selectedNode, graphPane);
                });


                // Add the undo button directly to the graphPane
                graphPane.getChildren().add(undoButton);

                // Position the undo button at the bottom-left of the graphPane
                undoButton.setLayoutX(10);  // 10px from the left
                undoButton.setLayoutY(graphPane.getHeight() - undoButton.getHeight() +25);  // 10px from the bottom
            }

            //If we're in game modes 2 or 3 create a randomly generated order for the nodes.
            for(int i=0;i< graph.nodes.size();i++) {
                randomOrderNodes.add(i);
            }
            Collections.shuffle(randomOrderNodes); // Create random order for nodes.

//            if (selectedNode != null) {
//                HandleNodeActions.deselectNode(selectedNode,graphPane); // Deselect the previously selected node
//            }
            //Select the first node in the order.Subsequent nodes in the order
            //will be selected by the handleColorChanged method after it colors a node, checking first
            //if we're in game mode 2/3.
            selectedNode = graph.nodes.get(randomOrderNodes.get(currentIndex));
            HandleEdgeActions.highlightEdges(selectedNode, graphPane);
            System.out.println("Current index is  "+ currentIndex + " Node number is  " + randomOrderNodes.get(currentIndex));

        }
        HBox topBar = new HBox(10);
        //if(randomOrder==true)topBar.setSpacing(450);
        //else topBar.setSpacing(520);


        //Button to fix edges after dragging a node
        Button fixEdgesButton = new Button("Fix Edges");
        fixEdgesButton.setStyle("-fx-background-color: blue; -fx-text-fill: white; -fx-font-weight: bold;-fx-padding: 10");
        fixEdgesButton.setOnAction(event -> fixEdges());

        //Button to uncolor a node in game 1.
        Button uncolorButton = new Button("Uncolor Node");
        uncolorButton.setOnAction(event ->uncolorNode());
        uncolorButton.setStyle("-fx-background-color: gray; -fx-text-fill: white; -fx-font-weight: bold;-fx-padding: 10");

        if(ChooseGameMode.getRandomOrderFlag()==false)statusLabel.setPrefWidth(700);
        else statusLabel.setPrefWidth(800);
        statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: green;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");
        statusLabel.setAlignment(Pos.TOP_CENTER);


        usedColorsLabel.setPrefWidth(200);
        usedColorsLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: black ;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");




        // Create the "Forfeit" button
        Button forfeitButton = new Button("Forfeit");
        forfeitButton.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold;-fx-padding: 10");
        forfeitButton.setOnAction(e -> {
            //If game is forfeited, stop the timer, and color the rest of the graph with desatur.
            forfeitPressed=true;
            stopTimer();
            statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: black;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");
            statusLabel.setText("You have forfeited the game!");
            if (graph != null) {
                // Run DSatur algorithm
                DSaturForGame.applyDSatur(graph, colorList, usedColors);
                System.out.println("dsatur finished");
                // Log the node colors for verification
                for (Node node : graph.nodes) {
                    System.out.println("Node " + node.id + " color: " + node.getNodeColor());
                }

                // Update the graph pane visuals (you handle the color changes in the pane)
                updateGraphPaneColors(graph, graphPane);
            }
            if(ChooseGameMode.getRandomOrderFlag()==true && selectedNode!=null)HandleNodeActions.deselectNode(selectedNode, graphPane);
        });


        // Create a VBox for vertical stacking
        VBox mainLayout = new VBox(20); // 10px spacing between components
        mainLayout.setStyle("-fx-background-color: white; -fx-padding: 20px;");

        // Add the button to the top
        HBox buttonContainer = new HBox(10);
        buttonContainer.setAlignment(Pos.TOP_RIGHT);


        //Quit button that takes us to game over screen.
        Button quitButton = new Button("Quit");
        quitButton.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold;-fx-padding: 10");
        quitButton.setOnAction(e -> {
            launchGameOverScreen(primaryStage);
            stopTimer();

        });
        buttonContainer.getChildren().add(quitButton);

        buttonContainer.getChildren().add(statusLabel);
        if(ChooseGameMode.getRandomOrderFlag()==false) buttonContainer.getChildren().add(uncolorButton);
        buttonContainer.getChildren().add(fixEdgesButton);
        buttonContainer.getChildren().add(forfeitButton);
        //adding the Game timer
        HBox timerbox = new HBox();
        timerbox.setAlignment(Pos.CENTER);
        Label timerLabel = new Label("Time : ");
        timerLabel.setStyle("-fx-font-weight: bold");
        timerLabel.setFont(new Font( 20));

        timerBoxText = new Text(formatTime(0));
        timerBoxText.setFont(new Font( 20));

        //Label for game score.
        Label scoreLabel = new Label("Score: 0");
        scoreLabel.setAlignment(Pos.CENTER_LEFT);
        scoreLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: black; -fx-font-size:20 ;-fx-padding: 10");
        scoreLabel.textProperty().bind(ScoringSystem.scoreProperty().asString("Score: %d"));
        HBox scoreLayout = new HBox(scoreLabel);

        timerbox.getChildren().addAll(timerLabel, timerBoxText,usedColorsLabel);

        //Start the timer when GraphDisplay is launched
        startTimer();

        // Add the color panel and graph pane in a horizontal layout
        HBox graphLayout = new HBox(20); // 20px spacing between components
        graphLayout.getChildren().addAll(colorPanel, graphPane);
        topBar.setPrefWidth(1530);
        topBar.getChildren().addAll(timerbox,scoreLayout,statusLabel,buttonContainer);


        // Add the button and graph layout to the main layout
        mainLayout.getChildren().addAll(topBar, graphLayout);

        // Set up the scene
        Scene scene = new Scene(mainLayout, appWidth, appHeight);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Make the graph pane zoomable
        ZoomablePane.makeZoomable(graphPane, graphContentGroup, scene);
    }

    public static Color getCircleColor(Node node, Pane graphPane) {
        return (Color) node.circle.getFill();
    }

    public static void updateGraphPaneColors(Graph graph, Pane graphPane) {
        for (Node node : graph.nodes) {
            node.circle.setFill(node.getNodeColor());
        }
    }

    private void launchGameOverScreen(Stage primaryStage) {
        try {
            GameOverScreen gameOver = new GameOverScreen(timePassed);
            gameOver.start(new Stage());
            primaryStage.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Uncolor a selected node, by making it gray, removing its color from the used colors list and lower
    //saturationd egree of neighbors.
    private void uncolorNode(){
        if(selectedNode!=null){
            selectedNode.setNodeColor(Color.LIGHTGRAY);
            selectedNode.circle.setFill(Color.LIGHTGRAY);
            for(Color color : usedColors){
                boolean isUsed = false;
                for(Node node : graph.nodes){
                    if(node.getNodeColor().equals(color)){
                        isUsed = true;
                    }
                }
                if(!isUsed){
                    usedColors.remove(color);
                    if(!forfeitPressed) usedColorsLabel.setText("Used Colors : " + usedColors.size());
//                System.out.println("remove color " + color );
//                System.out.println("updated color list "+  usedColors);
                }
            }

            HandleNodeActions.deselectNode(selectedNode, graphPane);
        }
        Node neighborOfSelectedNode=null;
        for (int neighborNumber: graph.nodes.get(selectedNode.id).neighbors ) {
            neighborOfSelectedNode = graph.nodes.get(neighborNumber);
            neighborOfSelectedNode.saturationDegree++;
            //System.out.println(neighborOfSelectedNode.id + " node incresead sat_degree = "+neighborOfSelectedNode.saturationDegree);

        }
    }

    private void fixEdges() {
        graphPane.getChildren().remove(graphContentGroup);
        graphContentGroup.getChildren().clear();
        //System.out.println("after clear " +graphContentGroup.getChildren().size());

        edgeLines.clear();
        for (ColEdge edge : graph.edges) {
            Node node1 = graph.nodes.get(edge.u);
            Node node2 = graph.nodes.get(edge.v);
            Line line = new Line(node1.x, node1.y, node2.x, node2.y);
            line.setStroke(Color.BLACK);
            graphContentGroup.getChildren().add(line); // Add to the graph content group

            // Add the line to the edgeLines list
            edgeLines.add(line);
        }
        for (Node node : graph.nodes) {
            Circle circle = new Circle(node.x, node.y, 10, node.getNodeColor());
            circle.setStroke(Color.BLACK);

            // Store the circle in the node for potential future reference
            node.circle = circle;
            if(ChooseGameMode.getRandomOrderFlag()==false){
                circle.setOnMouseClicked(e -> {
                    if (selectedNode != null) {
                        //System.out.println("deselected node" + selectedNode.id);
                        HandleNodeActions.deselectNode(selectedNode,graphPane); // Deselect the previously selected node
                    }
                    selectedNode = node;
                    //System.out.println("selected node" + node.id);
                    HandleEdgeActions.highlightEdges(node, graphPane);
                    selectedNode.circle.setStroke(Color.MEDIUMSEAGREEN);
                    selectedNode.circle.setStrokeWidth(3);  // Highlight the selected node
                    // Set the color of the selected node (you can update this to any color you want)
                });
            }
            // Variable to store the offset from the mouse position when dragging starts
            final double[] offset = new double[2];

            // When the mouse is pressed on the circle, record the initial position
            circle.setOnMousePressed(event -> {
                // Calculate the offset between the mouse position and circle position
                offset[0] = node.x - event.getSceneX();
                offset[1] = node.y - event.getSceneY();
            });

            // When the mouse is dragged, update the circle's position
            circle.setOnMouseDragged(event -> {
                // Update the circle's center based on mouse drag
                node.x = event.getSceneX() + offset[0];
                node.y = event.getSceneY() + offset[1];

                // Move the circle accordingly
                circle.setCenterX(node.x);
                circle.setCenterY(node.y);
            });

            graphContentGroup.getChildren().add(circle);
        }
        graphPane.getChildren().add(graphContentGroup);

        //System.out.println("after add " +graphContentGroup.getChildren().size());
        updateGraphPaneColors(graph, graphPane);
        if(ChooseGameMode.getRandomOrderFlag())HandleEdgeActions.highlightEdges(graph.nodes.get(randomOrderNodes.get(currentIndex)), graphPane);
        //ZoomablePane.updateElementVisibility(graphContentGroup,scene,graphPane);
    }

    public static void setGraph(Graph graphInstance) {
        graph = graphInstance;
    }
    public static void setGraphFromFile(String filePath) {
        inputfile = filePath;
    }
    public Pane getGraphPane(){
        return GraphDisplay.graphPane;
    }


    public void startTimer() {
        startTime = System.currentTimeMillis();
        running = true;
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (running) {
                    timePassed = System.currentTimeMillis() - startTime;
                    timerBoxText.setText(formatTime(timePassed));
                }
            }
        };
        timer.start();
    }

    public static void stopTimer() {
        running = false;
        timer.stop();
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
    public Graph getGraph() {
        return graph;
    }
}
