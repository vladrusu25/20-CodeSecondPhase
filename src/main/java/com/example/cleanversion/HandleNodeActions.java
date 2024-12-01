package com.example.cleanversion;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import java.util.function.Consumer;

import static com.example.cleanversion.GraphDisplay.*;

public class HandleNodeActions
{
    public static void deselectNode(Node selectedNode,Pane graphPane) {
        // Reset all nodes and edges to default appearance
        for (Line line : GraphDisplay.edgeLines) {
            line.setStroke(Color.BLACK);
            line.setStrokeWidth(1); // Reset to original stroke width
        }

        selectedNode.circle.setStroke(Color.BLACK);
        selectedNode.circle.setStrokeWidth(1);
        for(Node neighbor : selectedNode.getNeighborsNodes()){
            neighbor.circle.setStroke(Color.BLACK);
            neighbor.circle.setStrokeWidth(1);
        }
        GraphDisplay.selectedNode = null;
    }

    public static void handleColorChange(Node selectedNode, Color newColor, Pane graphPane) {
        // Update the color of the selected node
        // Increase the saturationDegree of neighbors
        int ok=1;
        Node neighborOfSelectedNode ;

        for(int neighborNumber: graph.nodes.get(selectedNode.id).neighbors ){
            neighborOfSelectedNode = graph.nodes.get(neighborNumber);
            if(newColor.equals(neighborOfSelectedNode.getNodeColor())) {
                System.out.println("Impossible to color this way, neighbor got this color");
                statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");
                statusLabel.setText("Status : Neighbor node already uses this color !");
                ok=0;
            }
            //else System.out.println("colors not equal");
        }
        if(ok==1){
            for (int neighborNumber: graph.nodes.get(selectedNode.id).neighbors ) {
                neighborOfSelectedNode = graph.nodes.get(neighborNumber);
                neighborOfSelectedNode.saturationDegree++;
                //System.out.println(neighborOfSelectedNode.id + " node incresead sat_degree = "+neighborOfSelectedNode.saturationDegree);

            }
            //color the selected node
            graph.nodes.get(selectedNode.id).setNodeColor(newColor);
            // If the color is not used before, add it to usedColors arraylist
            if(!usedColors.contains(newColor)) {
                usedColors.add(newColor);
                if(!forfeitPressed) usedColorsLabel.setText("Used Colors : " + usedColors.size());
                System.out.println("Updated usedColor list " + usedColors);
            }
            System.out.println("Node "+ selectedNode.id + " colored in " + selectedNode.nodeColor);
            // color the circle related to the node
            selectedNode.circle.setFill(newColor);

            if(GraphDisplay.randomOrder==true) {
                HandleNodeActions.deselectNode(GraphDisplay.selectedNode, graphPane);
                System.out.println("node deselected");
                GraphDisplay.currentIndex++;
                GraphDisplay.selectedNode = GraphDisplay.graph.nodes.get(GraphDisplay.randomOrderNodes.get(GraphDisplay.currentIndex));
                HandleEdgeActions.highlightEdges(GraphDisplay.selectedNode, graphPane);
            }
            statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: green;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");
            statusLabel.setText("Status : You selected a valid color !");
        }

        // Reset the edges and the outline to black after node is colored deselect it
        if(GraphDisplay.randomOrder==false) {
            HandleNodeActions.deselectNode(selectedNode, graphPane);
        }
    }

    public static void outlineNode(Node node, Color color, Pane graphPane) {
        // Helper method to outline a specific node
        node.circle.setStroke(color);
        node.circle.setStrokeWidth(3);
    }
    public static void syncNodeColorsWithCircles(Pane graphPane) {
        for (javafx.scene.Node graphNode : graphPane.getChildren()) {
            if (graphNode instanceof Circle) {
                Circle circle = (Circle) graphNode;

                // Find the corresponding Node based on coordinates
                for (Node node : graph.nodes) {
                    if (circle.getCenterX() == node.x && circle.getCenterY() == node.y) {
                        Color circleColor = (Color) circle.getFill();
                        node.setNodeColor(circleColor); // Sync the node color
                        System.out.println("Synced Node " + node.id + " with color: " + circleColor);
                        break;
                    }
                }
            }
        }
    }

}
