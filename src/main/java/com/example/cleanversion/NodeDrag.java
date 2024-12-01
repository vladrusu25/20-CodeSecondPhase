package com.example.cleanversion;

import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Circle;
import javafx.scene.transform.Transform;

public class NodeDrag {
    private double offsetX;
    private double offsetY;
    private boolean isDragging;
    private GraphDisplay graphDisplay;
    private ZoomablePane zoomablePane;

    public NodeDrag(GraphDisplay graphDisplay, ZoomablePane zoomablePane) {
        this.graphDisplay = graphDisplay;
        this.zoomablePane = zoomablePane;
        this.isDragging = false;
    }

    // Method to enable dragging for a node
    public void makeNodeDraggable(Circle circle, Node node) {
        // Mouse pressed event to start dragging
        circle.setOnMousePressed(event -> {
            if (isDragging) return; // Already dragging
            isDragging = true;
            offsetX = event.getSceneX() - circle.getCenterX();
            offsetY = event.getSceneY() - circle.getCenterY();
        });

        // Mouse dragged event to move the node
        circle.setOnMouseDragged(event -> {
            if (isDragging) {
                // Get current zoom factor
                double zoomFactor = zoomablePane.getZoomFactor();

                // Calculate the new position of the circle based on mouse position and zoom factor
                double newX = (event.getSceneX() - offsetX) / zoomFactor;
                double newY = (event.getSceneY() - offsetY) / zoomFactor;

                // Update the position of the circle
                circle.setCenterX(newX);
                circle.setCenterY(newY);

                // Update the node's position
                node.setCoordinates(newX, newY);
            }
        });

        // Mouse released event to stop dragging
        circle.setOnMouseReleased(event -> {
            if (isDragging) {
                isDragging = false;
            }
        });
    }
}
