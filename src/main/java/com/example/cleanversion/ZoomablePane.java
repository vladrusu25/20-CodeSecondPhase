package com.example.cleanversion;

import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.Pane;
import javafx.scene.Group;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Scale;

public class ZoomablePane {

    private static double zoomFactor = 1.0;  // Initial zoom factor
    private static final double MAX_ZOOM = 7.0;  // Max zoom value
    private static final double MIN_ZOOM = 0.05;  // Min zoom value

    private static double initialMouseX;
    private static double initialMouseY;

    public static void makeZoomable(Pane graphPane, Group graphContentGroup, Scene scene) {
        // Create a Scale transformation for the content inside the graphContentGroup
        Scale scale = new Scale();
        scale.setX(zoomFactor);
        scale.setY(zoomFactor);

        // Apply the scale transformation to the graphContentGroup (not the graphPane itself)
        graphContentGroup.getTransforms().add(scale);

        // Create a clipping rectangle to limit the content to the bounds of the graphPane
        Rectangle clip = new Rectangle(0, 0, graphPane.getWidth(), graphPane.getHeight());
        graphContentGroup.setClip(clip);  // Clip the content inside the graphPane bounds

        // Track if the user is dragging the graph content or not
        final boolean[] draggingGraph = {false};

        // Add mouse press event to check if we are starting to drag or select a node
        graphPane.setOnMousePressed((MouseEvent event) -> {
            initialMouseX = event.getSceneX();
            initialMouseY = event.getSceneY();
            draggingGraph[0] = !isNodeUnderMouse(event); // Set draggingGraph to false if the mouse is on a node
        });

        // Add mouse drag event for dragging the graph content or nodes
        graphPane.setOnMouseDragged((MouseEvent event) -> {
            if (draggingGraph[0]) {
                double deltaX = event.getSceneX() - initialMouseX;
                double deltaY = event.getSceneY() - initialMouseY;

                // Move the graph content as we drag (this will apply to both nodes and edges)
                for(javafx.scene.Node node : graphContentGroup.getChildren()){
                    if (node instanceof Line) {
                        node.setTranslateX(node.getTranslateX() + deltaX);
                        node.setTranslateY(node.getTranslateY() + deltaY);
                    }
                }
//                graphContentGroup.setTranslateX(graphContentGroup.getTranslateX() + deltaX);
//                graphContentGroup.setTranslateY(graphContentGroup.getTranslateY() + deltaY);

                for(Node node : GraphDisplay.graph.nodes){
                    node.setCoordinates(node.getX()+deltaX, node.getY()+deltaY);
                }


                // Update the initial mouse coordinates for the next drag move
                initialMouseX = event.getSceneX();
                initialMouseY = event.getSceneY();

                // Now, update the edge positions (but don't touch the nodes themselves)
                //updateNodePositionsAfterDrag();

                // Update element visibility after drag (optional)
                updateElementVisibility(graphContentGroup, scene, graphPane);
            }
        });

        // Add mouse release event to stop dragging the graph content
        graphPane.setOnMouseReleased((MouseEvent event) -> {
            draggingGraph[0] = false;
        });

        // Add the mouse scroll event for zooming in and out
        graphPane.setOnScroll((ScrollEvent event) -> {
            double delta = event.getDeltaY();  // Positive for scroll up, negative for scroll down

            // Calculate the scaling factor based on scroll direction
            double scaleFactor = (delta > 0) ? 1.1 : 1 / 1.1;

            // Calculate the zoom factor, ensuring it's within the bounds
            if (delta > 0 && zoomFactor * scaleFactor > MAX_ZOOM - 0.05) {
                zoomFactor = MAX_ZOOM - 0.05;
            } else if (delta < 0 && zoomFactor * scaleFactor < MIN_ZOOM + 0.05) {
                zoomFactor = MIN_ZOOM + 0.05;
            } else {
                zoomFactor *= scaleFactor;
            }

            // Apply the zoom scale to the graphContentGroup (not the graphPane)
            scale.setX(zoomFactor);
            scale.setY(zoomFactor);

            double centerX = graphPane.getWidth() / 2;
            double centerY = graphPane.getHeight() / 2;

            if (zoomFactor < MAX_ZOOM && zoomFactor > MIN_ZOOM) {
                // Recalculate translation to ensure centering
                double translateX = centerX - (zoomFactor * centerX);
                double translateY = centerY - (zoomFactor * centerY);
                graphContentGroup.setTranslateX(translateX);
                graphContentGroup.setTranslateY(translateY);
            } else {
                // Prevent translation when zoom is at max or min to avoid unwanted shifting
                graphContentGroup.setTranslateX(0);
                graphContentGroup.setTranslateY(0);
            }

            // Update node positions based on zoom level
            updateElementVisibility(graphContentGroup, scene, graphPane);
        });
    }

    private static void updateNodePositionsAfterDrag() {
        // Update edge positions based on new positions of the nodes, if needed.
        // Do NOT manually adjust node (circle) positions here.
        for (Node node : GraphDisplay.graph.nodes) {
            // If you want to update edges, here’s where you can do that
            // Use the new translated position of the nodes if necessary.
            // Do not manually change the node's position (circle) here.
        }
    }

    private static void updateNodePositionsAfterZoom() {
        // Update the position of the nodes based on zoom
        // Use zoom factor to scale positions of nodes if needed.
        // Make sure to adjust edges as well, but do NOT update node positions manually here.
        for (Node node : GraphDisplay.graph.nodes) {
            // Adjust edge connections, but avoid adjusting node (circle) positions.
        }
    }

    private static boolean isNodeUnderMouse(MouseEvent event) {
        // Determine if a node (circle) is under the mouse cursor
        for (Node node : GraphDisplay.graph.nodes) {
            if (node.circle.contains(event.getX(), event.getY())) {
                return true;
            }
        }
        return false;
    }

    private static void updateElementVisibility(Group graphContentGroup, Scene scene, Pane graphPane) {
        // Define the visible area using the provided coordinates in the scene (absolute coordinates)
        double xmin = 342;
        double xmax = 1470;
        double ymin = 80;
        double ymax = 755;

        // Convert scene coordinates to local coordinates (i.e., the coordinate system of the graphContentGroup)
        // We need to use the graphContentGroup's parent (i.e., the Pane or Scene) to transform the scene coordinates
        // to the local coordinate system of the graphContentGroup.

        // If the scene is the parent, we do not need to transform from scene to local;
        // otherwise, transform using the parent if the graphContentGroup is nested.
        double localXMin = graphContentGroup.sceneToLocal(xmin, ymin).getX();
        double localYMin = graphContentGroup.sceneToLocal(xmin, ymin).getY();
        double localXMax = graphContentGroup.sceneToLocal(xmax, ymax).getX();
        double localYMax = graphContentGroup.sceneToLocal(xmax, ymax).getY();

        // Create a clipping rectangle in the local coordinate system
        Rectangle clipRect = new Rectangle(localXMin, localYMin, localXMax - localXMin, localYMax - localYMin);

        // Set the clip for the graphContentGroup, this will restrict rendering of any nodes outside this rectangle
        graphContentGroup.setClip(clipRect);
    }

    public static double getZoomFactor() {
        return zoomFactor;
    }
    }
