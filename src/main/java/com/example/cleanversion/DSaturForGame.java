package com.example.cleanversion;

import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import java.util.ArrayList;

public class DSaturForGame {

    public static void applyDSatur(Graph graph, ArrayList<Color> colorList, ArrayList<Color> usedColors) {
        System.out.println("Initial Colors: " + colorList);
        System.out.println("Initial Used Colors: " + usedColors);

        PossibleColors possibleColors = new PossibleColors();

        // Find all uncolored nodes
        ArrayList<Node> uncoloredNodes = new ArrayList<>();
        for (Node node : graph.nodes) {
            if (node.nodeColor.equals(Color.LIGHTGRAY)) uncoloredNodes.add(node);
        }

        // Check if there are uncolored nodes
        if (uncoloredNodes.isEmpty()) {
            System.out.println("No uncolored nodes to process.");
            return;
        }

        // Process nodes until all are colored
        while (!uncoloredNodes.isEmpty()) {
            // Select node with the highest saturation degree
            Node selectedNode = uncoloredNodes.get(0);
            for (Node node : uncoloredNodes) {
                if (node.saturationDegree > selectedNode.saturationDegree) {
                    selectedNode = node;
                } else if (node.saturationDegree == selectedNode.saturationDegree) {
                    if (node.degree > selectedNode.degree) {
                        selectedNode = node;
                    }
                }
            }
            ArrayList<Node> neighborNodes = selectedNode.getNeighborsNodes();
            // Select a color for the node
            Color selectedColor = null;
            for (Color color : usedColors) {
                boolean canUseColor = true;

                for (Node neighborNode : neighborNodes) {
                    //System.out.println("Checking neighbor of Node " + selectedNode.id + ": " + neighborNode.id);
                    if (!neighborNode.getNodeColor().equals(Color.LIGHTGRAY)&&neighborNode.getNodeColor().equals(color)) {
                        canUseColor = false;
                        break;
                    }
                }
                if (canUseColor) {
                    //System.out.println("can use");
                    selectedColor = color;
                    break;
                }
            }

            // If no available color suits, add a new color
            if (selectedColor == null) {
                if(usedColors.size() <colorList.size()) {
                    for(Color color: colorList){
                        if(!usedColors.contains(color)) {
                            selectedColor = color;
                            usedColors.add(selectedColor);
                            //System.out.println("Added color: " + selectedColor);
                            break;
                        }
                    }
                }
                else{
                    selectedColor = possibleColors.getColor(usedColors.size());

                    usedColors.add(selectedColor);
                    colorList.add(selectedColor);
                    //to be fixed
                    //ColorPanel.addColorToPalette(selectedColor,ColorPanel.getLastRow(),GraphDisplay.graphPane);
                }
            }

            // Assign the selected color to the node
            selectedNode.setNodeColor(selectedColor);
            //System.out.println("Node " + selectedNode.id + " colored in " + selectedColor);

            // Remove the node from uncoloredNodes
            uncoloredNodes.remove(selectedNode);
            //HandleNodeActions.deselectNode(selectedNode,GraphDisplay.graphPane);

            // Update saturation degree of the neighbors
            for (int neighborId : selectedNode.neighbors) {
                Node neighbor = graph.nodes.get(neighborId);
                if (neighbor.getNodeColor() == Color.LIGHTGRAY) {
                    int uniqueColors = 0;
                    for (Node otherNeighbor : neighbor.getNeighborsNodes()) {
                        if (otherNeighbor.getNodeColor() != null && !otherNeighbor.getNodeColor().equals(Color.LIGHTGRAY)) {
                            uniqueColors++;
                        }
                    }
                    neighbor.saturationDegree = uniqueColors;
                }
            }
        }

        // Final log of node colors
        for (Node node : graph.nodes) {
            System.out.println("Node " + node.id + " final color: " + node.getNodeColor());
        }
        System.out.println("Final Colors: " + colorList);
        System.out.println("Final Used Colors: " + usedColors);
    }


}
