package com.example.cleanversion;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.ArrayList;

 class GraphDispla extends Application {

    public static Graph graph;
    private Node selectedNode = null; // Track the currently selected node
    private VBox colorPanel;
    private ArrayList<Line> edgeLines = new ArrayList<>(); // Track edges as lines
    private ArrayList<Color> colorList = new ArrayList<>(); // List to hold all colors

    @Override
    public void start(Stage primaryStage) {
        // Set the fixed size of the window
        double appWidth = 1530;  // 1500px width
        double appHeight = 815;  // 800px height
        primaryStage.setWidth(appWidth);
        primaryStage.setHeight(appHeight);
        primaryStage.setTitle("Graph Display with Edge Coloring");

        // Create a Pane for graph display
        Pane graphPane = new Pane();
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
                graphPane.getChildren().add(line);
                edgeLines.add(line); // Track the edge line
            }

            // Display nodes as circles
            for (Node node : graph.nodes) {
                Circle circle = new Circle(node.x, node.y, 20, Color.BLUE);
                circle.setStroke(Color.BLACK);
                circle.setOnMouseClicked(e -> {
                    if (selectedNode != null) {
                        deselectNode(graphPane); // Deselect the previously selected node
                    }
                    selectedNode = node;
                    highlightEdges(node, graphPane);
                    circle.setStroke(Color.RED);
                    circle.setStrokeWidth(3);
                });
                graphPane.getChildren().add(circle);
            }
        } else {
            System.err.println("Graph or its components (nodes/edges) are null!");
        }

        // Create the color panel on the left
        colorPanel = createColorPanel(graphPane);

        // Create the layout
        HBox layout = new HBox(20); // 20px spacing between panels
        layout.setStyle("-fx-background-color: white; -fx-padding: 75px 40px 40px 40px;");
        layout.getChildren().addAll(colorPanel, graphPane);

        // Set up the scene
        Scene scene = new Scene(layout, appWidth, appHeight);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    private HBox createRectangleButton(String label, Pane graphPane, VBox colorRows) {
        // Create a container (HBox) for button and label
        HBox buttonWithLabel = new HBox(10); // Horizontal box with 10px spacing
        buttonWithLabel.setAlignment(Pos.CENTER_LEFT); // Align children to the left

        // Create a StackPane to hold the Rectangle (button) and the Label (inside the button)
        StackPane buttonStack = new StackPane();

        // Create the button (Rectangle)
        Rectangle button = new Rectangle(130, 40, Color.GRAY);
        button.setStroke(Color.DARKGRAY);
        button.setStrokeWidth(2);

        // Create the label for the button
        Label buttonLabel = new Label(label);
        buttonLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold;");

        // Add the button and label to the StackPane (label will be on top of the button)
        buttonStack.getChildren().addAll(button, buttonLabel);

        // Set the button to fill the width of the available space in the HBox
        HBox.setHgrow(buttonStack, javafx.scene.layout.Priority.ALWAYS); // Make the button stretch to fill available space

        // Attach the event handler to the entire StackPane, not just the Rectangle
        buttonStack.setOnMouseClicked(e -> {
            if (label.equals("Random Color")) {
                Color randomColor;
                do {
                    // Generate a random color
                    randomColor = Color.color(Math.random(), Math.random(), Math.random());
                } while (colorList.contains(randomColor)); // Keep generating until the color is unique

                // Add the unique random color to the palette
                colorList.add(randomColor);

                // Debugging: Print the colorList after adding the random color
                System.out.println("Added unique random color: " + randomColor + " to colorList. Current colorList: " + colorList);

                // Check if the last row exists and has space for another color
                HBox lastRow = null;
                if (!colorRows.getChildren().isEmpty()) {
                    lastRow = (HBox) colorRows.getChildren().get(colorRows.getChildren().size() - 1);
                }

                // If the last row doesn't exist or is full (5 colors), create a new row
                if (lastRow == null || lastRow.getChildren().size() == 5) {
                    if (colorRows.getChildren().size() < 10) { // Limit to 10 rows
                        lastRow = new HBox(10); // Start a new row
                        colorRows.getChildren().add(lastRow); // Add new row to the color panel
                    } else {
                        return; // Prevent adding more colors if there are already 10 rows
                    }
                }

                // Add the new color to the last row
                addColorToPalette(randomColor, lastRow, graphPane);
            } else if (label.equals("Color Picker")) {
                // Show the color picker to pick a custom color
                ColorPicker colorPicker = new ColorPicker();
                colorPicker.setOnAction(colorEvent -> {
                    Color newColor = colorPicker.getValue();
                    if (selectedNode != null) {
                        handleColorChange(selectedNode, newColor, graphPane);
                        deselectNode(graphPane);
                    }
                });
                colorPicker.show();
            }
        });

        // Add the button stack to the HBox
        buttonWithLabel.getChildren().add(buttonStack);

        return buttonWithLabel;
    }
    private VBox createColorPanel(Pane graphPane) {
        VBox colorPanel = new VBox(10); // Vertical box with spacing
        colorPanel.setPrefWidth(300); // Fixed width for the color panel
        colorPanel.setPrefHeight(685); // Fixed height for the color panel
        colorPanel.setStyle("-fx-border-color: black; -fx-background-color: #f0f0f0; -fx-padding: 10;");

        Label title = new Label("Color Palette");
        title.setStyle("-fx-font-size: 25; -fx-font-weight: bold;");
        colorPanel.getChildren().add(title);

        // Create a VBox to hold multiple rows of colors (HBox for each row)
        VBox colorRows = new VBox(10); // 10px spacing between rows
        addDefaultColorsToPanel(colorRows, graphPane);

        // Create and add the random color button and color picker button
        HBox buttonBox = new HBox(5); // 5px spacing between buttons
        buttonBox.setStyle("-fx-padding: 5px;");

        // Add the buttons to the HBox, and make them stretch to fill the width
        buttonBox.getChildren().addAll(createRectangleButton("Random Color", graphPane, colorRows),
                createRectangleButton("Color Picker", graphPane, colorRows));

        // Set the VBox to allow the buttonBox to stick to the bottom
        VBox.setVgrow(colorRows, javafx.scene.layout.Priority.ALWAYS);
        colorPanel.setAlignment(Pos.TOP_CENTER);  // Align title and color rows at the top
        buttonBox.setAlignment(Pos.BOTTOM_LEFT); // Align buttons to the left with 5px margin

        // Add rows of colors and the buttons to the color panel
        colorPanel.getChildren().addAll(colorRows, buttonBox);

        return colorPanel;
    }
    private void addDefaultColorsToPanel(VBox colorRows, Pane graphPane) {
        // Default colors
        Color[] defaultColors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.PURPLE};

        // Start with a new row for the colors
        HBox colorRow = new HBox(10); // 10px spacing between color circles
        int colorsInRow = 0;

        for (Color color : defaultColors) {
            if (colorsInRow == 5) {
                colorRows.getChildren().add(colorRow); // Add the current row to the panel
                colorRow = new HBox(10); // Start a new row
                colorsInRow = 0;
            }
            addColorToPalette(color, colorRow, graphPane); // Add the color to the row
            colorsInRow++;
            colorList.add(color);
            //System.out.println("Added color: " + color + " to colorList. Current colorList: " + colorList);
        }

        // Add the last row (if it has any colors)
        if (colorsInRow > 0) {
            colorRows.getChildren().add(colorRow); // Add the remaining row
        }
    }

    private void addColorToPalette(Color color, HBox colorRow, Pane graphPane) {
        // Add a circle representing the color to the palette
        Circle colorCircle = new Circle(20, color);
        colorCircle.setStroke(Color.BLACK);

        // Set up event for color change on node selection
        colorCircle.setOnMouseClicked(e -> {
            if (selectedNode != null) {
                handleColorChange(selectedNode, color, graphPane);
                deselectNode(graphPane); // Deselect the node after color change
            }
        });

        // Add the new color circle to the current row (HBox)
        colorRow.getChildren().add(colorCircle);
    }

    private void highlightEdges(Node selectedNode, Pane graphPane) {
        for (int i = 0; i < graph.edges.size(); i++) {
            ColEdge edge = graph.edges.get(i);
            Line line = edgeLines.get(i);

            // Store original stroke width for resetting later
            double originalStrokeWidth = line.getStrokeWidth();

            if (edge.u == graph.nodes.indexOf(selectedNode)) {
                Node neighbor = graph.nodes.get(edge.v);
                line.setStroke(getNodeColor(neighbor, graphPane));
                line.setStrokeWidth(originalStrokeWidth * 2); // Make the edge thicker when selected
            } else if (edge.v == graph.nodes.indexOf(selectedNode)) {
                Node neighbor = graph.nodes.get(edge.u);
                line.setStroke(getNodeColor(neighbor, graphPane));
                line.setStrokeWidth(originalStrokeWidth * 2); // Make the edge thicker when selected
            }
        }
    }

    private Color getNodeColor(Node node, Pane graphPane) {
        for (javafx.scene.Node graphNode : graphPane.getChildren()) {
            if (graphNode instanceof Circle && ((Circle) graphNode).getCenterX() == node.x &&
                    ((Circle) graphNode).getCenterY() == node.y) {
                return (Color) ((Circle) graphNode).getFill();
            }
        }
        return Color.BLACK; // Default to black if no color is found
    }

    private void handleColorChange(Node selectedNode, Color newColor, Pane graphPane) {
        // Update the color of the selected node
        for (javafx.scene.Node node : graphPane.getChildren()) {
            if (node instanceof Circle && ((Circle) node).getCenterX() == selectedNode.x &&
                    ((Circle) node).getCenterY() == selectedNode.y) {
                ((Circle) node).setFill(newColor);
            }
        }

        // Reset the edges to black after node is colored
        deselectNode(graphPane);
    }

    private void deselectNode(Pane graphPane) {
        // Reset edge colors to black and original thickness
        for (int i = 0; i < edgeLines.size(); i++) {
            Line line = edgeLines.get(i);
            line.setStroke(Color.BLACK);
            line.setStrokeWidth(1); // Reset to original stroke width
        }

        // Reset node highlight
        if (selectedNode != null) {
            for (javafx.scene.Node node : graphPane.getChildren()) {
                if (node instanceof Circle && ((Circle) node).getCenterX() == selectedNode.x &&
                        ((Circle) node).getCenterY() == selectedNode.y) {
                    ((Circle) node).setStroke(Color.BLACK);
                    ((Circle) node).setStrokeWidth(1);
                }
            }
            selectedNode = null;
        }
    }

    public static void setGraph(Graph graphInstance) {
        graph = graphInstance;
    }

    public static void main(String[] args) {
        Graph graph = GraphGenerator.generateGraph(6, 8);
//        String inputfile="./src/main/resources/graph1.txt";
//        Graph graph = new Graph();
//        FileGraphReader.readFromFile(inputfile,graph);
        GraphDispla.setGraph(graph);
        launch(args);
    }
}
