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

    private static double zoomFactor = 1.0;  // initial zoom factor
    private static final double MAX_ZOOM = 7.0;  // max zoom value
    private static final double MIN_ZOOM = 0.05;  // min zoom value

    private static double initialMouseX;
    private static double initialMouseY;

    public static void makeZoomable(Pane graphPane, Group graphContentGroup, Scene scene) {
        // create a Scale transformation for the content inside the graphContentGroup (to be used while zooming)
        Scale scale = new Scale();
        scale.setX(zoomFactor);
        scale.setY(zoomFactor);

        // apply the scale transformation to the graphContentGroup
        graphContentGroup.getTransforms().add(scale);

        // create a clipping rectangle to limit the content to the bounds of the graphPane
        Rectangle clip = new Rectangle(0, 0, graphPane.getWidth(), graphPane.getHeight());
        graphContentGroup.setClip(clip);  // clip the content inside the graphPane bounds when the graph is dispayed initially

        // used to track if the user is dragging the graph content or not
        final boolean[] draggingGraph = {false};

        // add mouse press event to check if we are starting to drag or select a node
        graphPane.setOnMousePressed((MouseEvent event) -> {
            initialMouseX = event.getSceneX();
            initialMouseY = event.getSceneY();
            draggingGraph[0] = !isNodeUnderMouse(event); // set draggingGraph to false if the mouse is on a node
        });

        // add mouse drag event for dragging the graph content or nodes
        graphPane.setOnMouseDragged((MouseEvent event) -> {
            if (draggingGraph[0]) {
                double deltaX = event.getSceneX() - initialMouseX;
                double deltaY = event.getSceneY() - initialMouseY;

                // move the graph content as we drag (this will apply to both nodes and edges)
                for(javafx.scene.Node node : graphContentGroup.getChildren()){
                    if (node instanceof Line) {
                        node.setTranslateX(node.getTranslateX() + deltaX);
                        node.setTranslateY(node.getTranslateY() + deltaY);
                    }
                }

                //update the coordinates for each node after dragging
                for(Node node : GraphDisplay.graph.nodes){
                    node.setCoordinates(node.getX()+deltaX, node.getY()+deltaY);
                }

                // update the initial mouse coordinates for the next drag move
                initialMouseX = event.getSceneX();
                initialMouseY = event.getSceneY();

                // update element visibility after drag
                updateElementVisibility(graphContentGroup, scene, graphPane);
            }
        });

        // add mouse release event to stop dragging the graph content
        graphPane.setOnMouseReleased((MouseEvent event) -> {
            draggingGraph[0] = false;
        });

        // add the mouse scroll event for zooming in and out
        graphPane.setOnScroll((ScrollEvent event) -> {
            double delta = event.getDeltaY();  // positive for scroll up, negative for scroll down

            // calculate the scaling factor based on scroll direction
            double scaleFactor = (delta > 0) ? 1.1 : 1 / 1.1;

            // calculate the zoom factor, ensuring it's within the bounds , if it goes to the min/max value it acts weird
            if (delta > 0 && zoomFactor * scaleFactor > MAX_ZOOM - 0.05) {
                zoomFactor = MAX_ZOOM - 0.05;
            } else if (delta < 0 && zoomFactor * scaleFactor < MIN_ZOOM + 0.05) {
                zoomFactor = MIN_ZOOM + 0.05;
            } else {
                zoomFactor *= scaleFactor;
            }

            // apply the zoom scale to the graphContentGroup
            scale.setX(zoomFactor);
            scale.setY(zoomFactor);

            double centerX = graphPane.getWidth() / 2;
            double centerY = graphPane.getHeight() / 2;

            if (zoomFactor < MAX_ZOOM && zoomFactor > MIN_ZOOM) {
                // recalculate translation to ensure centering
                double translateX = centerX - (zoomFactor * centerX);
                double translateY = centerY - (zoomFactor * centerY);
                graphContentGroup.setTranslateX(translateX);
                graphContentGroup.setTranslateY(translateY);
            } else {
                // prevent translation when the zoomFactor is at max or min to avoid unwanted shifting
                graphContentGroup.setTranslateX(0);
                graphContentGroup.setTranslateY(0);
            }

            // call updateElementVisibility after each zoom to make sure the elements stay within borders
            updateElementVisibility(graphContentGroup, scene, graphPane);
        });
    }

    private static boolean isNodeUnderMouse(MouseEvent event) {
        // determine if a node (circle) is under the mouse cursor
        for (Node node : GraphDisplay.graph.nodes) {
            if (node.circle.contains(event.getX(), event.getY())) {
                return true;
            }
        }
        return false;
    }

    public static void updateElementVisibility(Group graphContentGroup, Scene scene, Pane graphPane) {
        // Define the visible area using the provided coordinates in the scene (absolute coordinates)
        double xmin = 342;
        double xmax = 1470;
        double ymin = 90;
        double ymax = 755;

        double localXMin = graphContentGroup.sceneToLocal(xmin, ymin).getX();
        double localYMin = graphContentGroup.sceneToLocal(xmin, ymin).getY();
        double localXMax = graphContentGroup.sceneToLocal(xmax, ymax).getX();
        double localYMax = graphContentGroup.sceneToLocal(xmax, ymax).getY();

        // create a clipping rectangle in the local coordinate system (of the graph display scene)
        Rectangle clipRect = new Rectangle(localXMin, localYMin, localXMax - localXMin, localYMax - localYMin);

        // set the clip for the graphContentGroup, this will restrict rendering of any nodes and edges outside this rectangle
        graphContentGroup.setClip(clipRect);
    }

    public static double getZoomFactor() {
        return zoomFactor;
    }
    }
