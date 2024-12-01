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

public class ColorPanel {
    static HBox lastRow = null;
    public static VBox createColorPanel(Pane graphPane) {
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

        // Start with a new row for the colors
        HBox colorRow = new HBox(10); // 10px spacing between color circles
        int colorsInRow = 0;

        for (Color color : defaultColors) {
            if (colorsInRow == 5) {
                colorRows.getChildren().add(colorRow); // Add the current row to the panel
                colorRow = new HBox(10); // Start a new row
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

    public static HBox createRectangleButton(String label, Pane graphPane, VBox colorRows) {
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
                if(GraphDisplay.colorList.size() > 50) {
                    System.out.println("Max number of colors in color palette has been reached");
                }
                else {
                    Color randomColor = GraphDisplay.possibleColors.getColor(GraphDisplay.colorList.size());
//                Color randomColor;
//                do {
//                    // Generate a random color
//                    randomColor = Color.color(Math.random(), Math.random(), Math.random());
//                } while (colorList.contains(randomColor)); // Keep generating until the color is unique

                    // Add the unique random color to the palette
                    GraphDisplay.colorList.add(randomColor);

                    // Debugging: Print the colorList after adding the random color
                    System.out.println("Added unique random color: " + randomColor + " to colorList. Current colorList: " + GraphDisplay.colorList);

                    // Check if the last row exists and has space for another color
                    //HBox lastRow = null;
                    if (!colorRows.getChildren().isEmpty()) {
                        lastRow = (HBox) colorRows.getChildren().get(colorRows.getChildren().size() - 1);
                    }

                    // If the last row doesn't exist or is full (5 colors), create a new row
                    if (lastRow == null || lastRow.getChildren().size() == 5) {
                        if (colorRows.getChildren().size() < 10) { // Limit to 10 rows
                            lastRow = new HBox(10); // Start a new row
                            colorRows.getChildren().add(lastRow);
                            // Add new row to the color panel
                        } else {
                            return; // Prevent adding more colors if there are already 10 rows
                        }
                    }

                    // Add the new color to the last row
                    addColorToPalette(randomColor, lastRow, graphPane);}
            } else if (label.equals("Hint")) {

                HintButton1.applyHint1();
            }
        });
        // Add the button stack to the HBox
        buttonWithLabel.getChildren().add(buttonStack);

        return buttonWithLabel;
    }

    public static void addColorToPalette(Color color, HBox colorRow, Pane graphPane) {
        // Add a circle representing the color to the palette
        Circle colorCircle = new Circle(20, color);
        colorCircle.setStroke(Color.BLACK);

        // Set up event for color change on node selection
        colorCircle.setOnMouseClicked(e -> {
            //System.out.println(GraphDisplay.selectedNode.getId()+"colored in "+ getColorFromCircle(colorCircle));
            if (GraphDisplay.selectedNode != null) {
                GraphDisplay.selectedNode.setNodeColor(getColorFromCircle(colorCircle));

                HandleNodeActions.handleColorChange(GraphDisplay.selectedNode, getColorFromCircle(colorCircle), graphPane);

                //HandleNodeActions.deselectNode(GraphDisplay.selectedNode,graphPane); // Deselect the node after color change
            }
        });

        // Add the new color circle to the current row (HBox)
        colorRow.getChildren().add(colorCircle);
    }

    public static Color getColorFromCircle(Circle circle) {
        // Return the fill color of the Circle
        return (Color) circle.getFill();
    }

    public static HBox getLastRow() {
        return lastRow;
    }

}
