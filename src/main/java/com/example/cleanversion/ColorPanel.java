package com.example.cleanversion;

import javafx.geometry.Pos;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

import static com.example.cleanversion.GraphDisplay.statusLabel;

public class ColorPanel {
    static HBox lastRow = null;
    static VBox colorRows=null;
    static Circle hintedCircle=null;

    public static VBox createColorPanel(Pane graphPane) {
        // Create Vertical box with 10px spacing for color panel.
        VBox colorPanel = new VBox(10);
        //Set Color Panel's dimensions and style.
        colorPanel.setPrefWidth(300);
        colorPanel.setPrefHeight(685);
        colorPanel.setStyle("-fx-border-color: black; -fx-background-color: #f0f0f0; -fx-padding: 10;");

        //Add title "Color Palette"
        Label title = new Label("Color Palette");
        title.setStyle("-fx-font-size: 25; -fx-font-weight: bold;");
        colorPanel.getChildren().add(title);

        // Create a VBox to hold multiple rows of colors
        // Each row is an HBox
        colorRows = new VBox(10); //10 px spacing
        addDefaultColorsToPanel(colorRows, graphPane);//Add the first 5 default colors to the panel.

        // Create an HBox for the "Random Color" and "Hint buttons at the bottom.
        HBox buttonBox = new HBox(5); // 5px spacing between buttons
        buttonBox.setStyle("-fx-padding: 5px;");

        // Add the "Random Color" and "Hint buttons to the HBox, and make them stretch to fill the width
        buttonBox.getChildren().addAll(createRectangleButton("Random Color", graphPane, colorRows),
                createRectangleButton("Hint", graphPane, colorRows));

        // Set the VBox to allow the buttonBox to stick to the bottom
        VBox.setVgrow(colorRows, javafx.scene.layout.Priority.ALWAYS);
        colorPanel.setAlignment(Pos.TOP_CENTER);  // Align title and color rows at the top
        buttonBox.setAlignment(Pos.BOTTOM_LEFT); // Align buttons to the left with 5px margin

        // Add rows of colors and the buttons to the color panel
        colorPanel.getChildren().addAll(colorRows, buttonBox);

        return colorPanel;
    }

    public static void addDefaultColorsToPanel(VBox colorRows, Pane graphPane) {
        // Default colors
        Color[] defaultColors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.ORANGE};

        // Start with the first row for the colors
        HBox colorRow = new HBox(10); // 10px spacing between color circles
        int colorsInRow = 0;

        //Add the default colors to the first row.
        for (Color color : defaultColors) {//If there's more than 5 default colors, add a new row.
            if (colorsInRow == 5) {
                colorRows.getChildren().add(colorRow);
                colorRow = new HBox(10);
                colorsInRow = 0;
                lastRow = colorRow;
            }
            addColorToPalette(color, colorRow, graphPane); // Add the color to the row
            colorsInRow++;
            GraphDisplay.colorList.add(color);
            //System.out.println("Added color: " + color + " to colorList. Current colorList: " + colorList);
        }

        // Add the last row (if it has any colors)
        if (colorsInRow > 0) {
            colorRows.getChildren().add(colorRow); // Add the remaining row
        }
    }

    //Create an HBox and its buttons for Color Panel.
    public static HBox createRectangleButton(String label, Pane graphPane, VBox colorRows) {
        // Create a container (HBox) for button and label
        HBox buttonWithLabel = new HBox(10); // Horizontal box with 10px spacing
        buttonWithLabel.setAlignment(Pos.CENTER_LEFT); // Align children to the left

        // Create a StackPane to hold the buttons and the labels inside them.
        StackPane buttonStack = new StackPane();

        // Create the button,set dimensions, color and width of outline.
        Rectangle button = new Rectangle(130, 40, Color.GRAY);
        button.setStroke(Color.DARKGRAY);
        button.setStrokeWidth(2);

        // Create the label for the button
        Label buttonLabel = new Label(label);
        buttonLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold;");

        // Add the button and its label to the StackPane
        buttonStack.getChildren().addAll(button, buttonLabel);

        // Set the button to fill the width of the available space in the HBox
        HBox.setHgrow(buttonStack, javafx.scene.layout.Priority.ALWAYS);

        // Attach the event handler for mouse click to the entire stack pane.
        buttonStack.setOnMouseClicked(e -> {
            //If the clciked button is "random color, do the following.
            if (label.equals("Random Color")) {
                //Color Panel can't hold more than 50 colors
                if(GraphDisplay.colorList.size() > 50) {
                    System.out.println("Max number of colors in color palette has been reached");
                }
                else {
                    //Get a unique random color from the possibleColors class.
                    Color randomColor = GraphDisplay.possibleColors.getColor(GraphDisplay.colorList.size());

                    // Add the unique random color to the palette
                    GraphDisplay.colorList.add(randomColor);

                    // Debugging: Print the colorList after adding the random color
                    System.out.println("Added unique random color: " + randomColor + " to colorList. Current colorList: " + GraphDisplay.colorList);

                    // Check if the last row exists and has space for another color
                    if (!colorRows.getChildren().isEmpty()) {
                        lastRow = (HBox) colorRows.getChildren().get(colorRows.getChildren().size() - 1);
                    }

                    // If the last row doesn't exist or is full (5 colors), create a new row
                    if (lastRow == null || lastRow.getChildren().size() == 5) {
                        if (colorRows.getChildren().size() < 10) { // Limit to 10 rows, so we can only have 50 colors
                            lastRow = new HBox(10); // Start a new row
                            colorRows.getChildren().add(lastRow);// Add new row to the color panel
                        } else {
                            return; // Prevent adding more colors if there are already 10 rows
                        }
                    }

                    // Add the new color to the last row
                    addColorToPalette(randomColor, lastRow, graphPane);}
            }
            //If the clicked button is the hint button,do the following.
            else {
                //If we're in game mode 1, use its hint function and display the appropriate message.
                if(ChooseGameMode.getRandomOrderFlag()==false) {
                    statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: black;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");
                    statusLabel.setText("Hint : Color the node highlighted in yellow");
                    HintButton1.applyHint1();
                }
                //If we're in game mode 2 or 3, use its hint function and display the appropriate message.
                else {
                    hintForGames2And3(GraphDisplay.selectedNode,graphPane);
                    statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: black;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");
                    statusLabel.setText("Hint : Use the highlighted color from the palette");
                }
            }
        });
        // Add the button stack to the HBox
        buttonWithLabel.getChildren().add(buttonStack);

        return buttonWithLabel;
    }

    // Add a circle representing the color to the palette
    public static void addColorToPalette(Color color, HBox colorRow, Pane graphPane) {
        Circle colorCircle = new Circle(20, color);
        colorCircle.setStroke(Color.BLACK);

        // If the circle is clicked do the following.
        colorCircle.setOnMouseClicked(e -> {
            //If the user has selected a node, use the handleColorChange method to color it.
            if (GraphDisplay.selectedNode != null) {
                GraphDisplay.selectedNode.setNodeColor(getColorFromCircle(colorCircle));

                HandleNodeActions.handleColorChange(GraphDisplay.selectedNode, getColorFromCircle(colorCircle), graphPane);

                //HandleNodeActions.deselectNode(GraphDisplay.selectedNode,graphPane); // Deselect the node after color change
            }
        });

        // Add the new color circle to the current row (HBox)
        colorRow.getChildren().add(colorCircle);
    }

    //Hint function for games 2 and 3: highlights the first color not used by the selected node's neighbors.
    //If no such color exists in the color panel, displays the message to generate a new color.
    public static void hintForGames2And3(Node selectedNode, Pane graphpane) {
        //Use this flag to inform the handleColorChange method later that a hinted color is
        //highlighted and it should undo that when a new node is colored.
        HandleNodeActions.isHintActive = true;
        Node neighborOfSelectedNode ;
        boolean isColorUsedByNeighbors=false;

        if (colorRows != null) {
            //Go through every row in colorRows
            for (javafx.scene.Node rowNode : colorRows.getChildren()) {
                if (rowNode instanceof HBox) {
                    //go through every color circle in the row

                    HBox colorRow = (HBox) rowNode;
                    for (javafx.scene.Node circleNode : colorRow.getChildren()) {
                        if (circleNode instanceof Circle) {
                            //Get the circle and its color.
                            Circle colorCircle = (Circle) circleNode; // Cast to Circle
                            Color circleColor = (Color) colorCircle.getFill(); // Get the color

                            //check if the color is the same as the color of any of
                            //the selected node's neighbors.
                            for(int neighborNumber: GraphDisplay.graph.nodes.get(selectedNode.id).neighbors ){
                                neighborOfSelectedNode = GraphDisplay.graph.nodes.get(neighborNumber);
                                if(circleColor.equals(neighborOfSelectedNode.getNodeColor())) {
                                    isColorUsedByNeighbors=true;
                                    break;
                                }
                            }
                            //if none of the selected nodes are the same color as
                            //the color we're checking then this color can be used
                            //so we select this color circle to hint at.
                            if(isColorUsedByNeighbors==false) {
                                hintedCircle=colorCircle;
                                break;
                            }
                            //Otherwise reset the flag and try for the next color.
                            else {
                                isColorUsedByNeighbors=false;
                            }
                        }
                    }
                }
            }
            //Highlight the hinted color
            if(hintedCircle!=null) {
                highlightColorCircle(hintedCircle,5);
            }
            else {
                System.out.println("You'll need a new color");
            }
        } else {
            System.out.println("Color panel is empty!");
        }
    }

    public static void highlightColorCircle(Circle hintedCircle, int width) {
        hintedCircle.setStrokeWidth(width);
    }

    public static Color getColorFromCircle(Circle circle) {
        // Return the fill color of the Circle
        return (Color) circle.getFill();
    }

    public static HBox getLastRow() {
        return lastRow;
    }

}
