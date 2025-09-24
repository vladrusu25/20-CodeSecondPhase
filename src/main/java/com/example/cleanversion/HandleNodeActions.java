package com.example.cleanversion;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

import static com.example.cleanversion.GraphDisplay.*;

public class HandleNodeActions
{
    public static boolean isHintActive=false;

    public static void deselectNode(Node selectedNode,Pane graphPane) {
        // reset all nodes and edges to default
        for (Line line : GraphDisplay.edgeLines) {
            line.setStroke(Color.BLACK);
            line.setStrokeWidth(1);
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
        // update the color of the selected node
        // increase the saturationDegree of neighbors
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
            statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: green;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");
            statusLabel.setText("Status : You selected a valid color !");
            for (int neighborNumber: graph.nodes.get(selectedNode.id).neighbors ) {
                neighborOfSelectedNode = graph.nodes.get(neighborNumber);
                neighborOfSelectedNode.saturationDegree++;
                //System.out.println(neighborOfSelectedNode.id + " node incresead sat_degree = "+neighborOfSelectedNode.saturationDegree);
            }
            //color the selected node
            graph.nodes.get(selectedNode.id).setNodeColor(newColor);
            // if the color is not used before, add it to usedColors arraylist
            if(!usedColors.contains(newColor)) {
                usedColors.add(newColor);
                if(!forfeitPressed) usedColorsLabel.setText("Used Colors : " + usedColors.size());
                System.out.println("Updated usedColor list " + usedColors);
                System.out.println("Updated usedColor list " + usedColors);
            }
            System.out.println("Node "+ selectedNode.id + " colored in " + selectedNode.nodeColor);
            // color the circle related to the node
            selectedNode.circle.setFill(newColor);

            if(!forfeitPressed)ScoringSystem.updateScore();

            if(ChooseGameMode.getRandomOrderFlag()==true) {
                HandleNodeActions.deselectNode(GraphDisplay.selectedNode, graphPane);
                System.out.println("node deselected");
                GraphDisplay.currentIndex++;
                GraphDisplay.selectedNode = GraphDisplay.graph.nodes.get(GraphDisplay.randomOrderNodes.get(GraphDisplay.currentIndex));
                HandleEdgeActions.highlightEdges(GraphDisplay.selectedNode, graphPane);
            }

            // if the hinted node is colored, reset the hintActive variable
            if(isHintActive==true && ChooseGameMode.getRandomOrderFlag()==true) {
                    ColorPanel.hintedCircle.setStrokeWidth(1);
                    isHintActive=false;
            }
        }

        // reset the edges and the outline to black after node is colored deselect it
        if(ChooseGameMode.getRandomOrderFlag()==false) {
            HandleNodeActions.deselectNode(selectedNode, graphPane);
        }
        boolean allColored = true;
        for(Node node : graph.nodes){
            if(node.getNodeColor().equals(Color.LIGHTGRAY))allColored=false;
        }
        if(allColored) {
            GraphDisplay.stopTimer();
            statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: green;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");
            GraphDisplay.statusLabel.setText("You have completed the game!");
        }
    }

    public static void UndoMove(Node selectedNode,Pane graphPane) {
        //check that at least one move has been made
        if(GraphDisplay.currentIndex>0) {

            Node neighborOfSelectedNode ;

            //deselect current node and select previous node in the random order.
            HandleNodeActions.deselectNode(GraphDisplay.selectedNode, graphPane);
            GraphDisplay.currentIndex--;
            GraphDisplay.selectedNode = GraphDisplay.graph.nodes.get(GraphDisplay.randomOrderNodes.get(GraphDisplay.currentIndex));
            HandleEdgeActions.highlightEdges(GraphDisplay.selectedNode, graphPane);



            //lower the saturation degree of the neighbors.
            for (int neighborNumber: graph.nodes.get(GraphDisplay.selectedNode.id).neighbors ) {
                neighborOfSelectedNode = graph.nodes.get(neighborNumber);
                if(neighborOfSelectedNode.saturationDegree>0) {
                    neighborOfSelectedNode.saturationDegree--;
                }
            }

            //check if the color is used by any other nodes, and if not
            //remove it from usedColors
            boolean isColorElsewhere=false;
            for (Node node : graph.nodes) {
                if(node.getId()!=GraphDisplay.selectedNode.getId()
                        && node.getNodeColor()==GraphDisplay.selectedNode.getNodeColor()) {
                    isColorElsewhere=true;
                    break;
                }
            }
            if(isColorElsewhere==false) {
                usedColors.remove(GraphDisplay.selectedNode.getNodeColor());
                System.out.println("updated usedColor list " + usedColors);
                if(!forfeitPressed) usedColorsLabel.setText("Used Colors : " + usedColors.size());
            }

            //uncolor the node
            GraphDisplay.selectedNode.circle.setFill(Color.LIGHTGRAY);
            GraphDisplay.selectedNode.setNodeColor(Color.LIGHTGRAY);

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

    public static void setIsHintActive(boolean state) {
        isHintActive=state;
    }

}
