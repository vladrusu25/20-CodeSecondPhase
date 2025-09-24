package com.example.cleanversion;

import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Circle;
import javafx.scene.transform.Transform;
// already implemented in the graphdisplay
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

    // method that makes a node become draggable ( you can change its position by dragging it)
    public void makeNodeDraggable(Circle circle, Node node) {

        circle.setOnMousePressed(event -> {
            if (isDragging) return; // dont to anything if is already that node
            isDragging = true;
            offsetX = event.getSceneX() - circle.getCenterX();
            offsetY = event.getSceneY() - circle.getCenterY();
        });


        circle.setOnMouseDragged(event -> {
            if (isDragging) {
                // Get current zoom factor
                double zoomFactor = zoomablePane.getZoomFactor();

                // calculate the new position of the node
                double newX = (event.getSceneX() - offsetX) / zoomFactor;
                double newY = (event.getSceneY() - offsetY) / zoomFactor;

                // update circle position
                circle.setCenterX(newX);
                circle.setCenterY(newY);

                // update node position
                node.setCoordinates(newX, newY);
            }
        });


        circle.setOnMouseReleased(event -> {
            if (isDragging) {
                isDragging = false;
            }
        });
    }
}
