package com.example.cleanversion;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

import static com.example.cleanversion.GraphDisplay.edgeLines;
import static com.example.cleanversion.GraphDisplay.graph;

public class HandleEdgeActions {
    public static void highlightEdges(Node selectedNode, Pane graphPane) {
        // Highlight the selected node with MEDIUMSEAGREEN
        if(selectedNode!=null)GraphDisplay.selectedNode.circle.setStroke(Color.MEDIUMSEAGREEN);
        if(selectedNode!=null)GraphDisplay.selectedNode.circle.setStrokeWidth(3);


        for(int i=0;i<selectedNode.neighbors.size();i++) {
            int neighborID = selectedNode.neighbors.get(i);
            Node neighborNode = graph.nodes.get(neighborID);
            HandleNodeActions.outlineNode(neighborNode, Color.RED, graphPane);
        }

        for (int i = 0; i < graph.edges.size(); i++) {
            ColEdge edge = graph.edges.get(i);
            Line line = edgeLines.get(i);

            // Store original stroke width for resetting later
            double originalStrokeWidth = line.getStrokeWidth();

            if (edge.u == graph.nodes.indexOf(selectedNode)) {
                Node neighbor = graph.nodes.get(edge.v);
                line.setStroke(GraphDisplay.getCircleColor(neighbor, graphPane));
                line.setStrokeWidth(originalStrokeWidth * 3); // Make the edge thicker when selected
            } else if (edge.v == graph.nodes.indexOf(selectedNode)) {
                Node neighbor = graph.nodes.get(edge.u);
                line.setStroke(GraphDisplay.getCircleColor(neighbor, graphPane));
                line.setStrokeWidth(originalStrokeWidth * 3); // Make the edge thicker when selected
            }
        }
    }
}
