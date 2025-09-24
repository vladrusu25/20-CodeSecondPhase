package com.example.cleanversion;

import java.util.HashSet;
import java.util.*;

public class DSatur {
    public static int Desatur(Graph graph) {
        System.out.println("desatur called");
        //Intiliaze chromatic number and get number of nodes.
        int chromaticNumber = 0;
        int n = graph.nodes.size();

        Set<Integer> uncoloredNodes = new HashSet<>();
        for (int i = 0; i < n; i++) {
            if(graph.nodes.get(i).color==0)uncoloredNodes.add(i);
        }

        while (!uncoloredNodes.isEmpty()) {
            int chosenNodeId = -1;
            int maxDegree = -1;
            int maxSaturation = -1;

            // STEP 1 : SELECT A VERTEX TO WORK WITH
            // find uncolored node with highest saturation degree
            for (int nodeId : uncoloredNodes) {
                Node node = graph.nodes.get(nodeId);

                Set<Integer> neighborColors = new HashSet<>();
                for (int neighborId : node.neighbors) {
                    int neighborColor = graph.nodes.get(neighborId).color;
                    if (neighborColor != 0) { // Neighbor is colored
                        neighborColors.add(neighborColor);
                    }
                }
                node.saturationDegree = neighborColors.size(); // Update saturation degree

                if (node.saturationDegree > maxSaturation) {
                    maxSaturation = node.saturationDegree;
                    maxDegree = node.degree;
                    chosenNodeId = nodeId;
                    //In case of tie, pick node with highest number of neighbors.
                } else if (node.saturationDegree == maxSaturation) {
                    if (node.degree > maxDegree) {
                        maxDegree = node.degree;
                        chosenNodeId = nodeId;
                    }
                }

            }

            // STEP 2 : ASSIGN A COLOR

            Node chosenNode = graph.nodes.get(chosenNodeId);

            // collect used colors of neighbors
            Set<Integer> usedColors = new HashSet<>();
            for (int neighborId : chosenNode.neighbors) {
                int neighborColor = graph.nodes.get(neighborId).color;
                if (neighborColor != 0) {
                    usedColors.add(neighborColor);
                }
            }

            // find the smallest color not used by neighbors
            int colorCounter = 1;
            while (usedColors.contains(colorCounter)) {
                colorCounter++;
            }

            chosenNode.color = colorCounter;

            // step 3 : Update chromatic number
            if (colorCounter > chromaticNumber) {
                chromaticNumber = colorCounter;
            }

            uncoloredNodes.remove(chosenNodeId);
        }
        return chromaticNumber;
    }
}
