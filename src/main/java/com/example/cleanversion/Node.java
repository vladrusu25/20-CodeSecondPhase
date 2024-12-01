package com.example.cleanversion;

import java.util.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Node {
    public int id;
    public int degree;
    public int saturationDegree;
    public int color;  // Keep as int for color
    public Color nodeColor;
    public ArrayList<Integer> neighbors;
    public ArrayList<Node> neighborsNodes;
    Circle circle;
    // Fields for rendering coordinates
    public double x;
    public double y;

    // Fields for tracking mouse offset during drag
    public double xOffset = 0;
    public double yOffset = 0;

    // Constructor with specific coordinates
    public Node(int id, double x, double y) {
        this.id = id;
        this.degree = 0;
        this.saturationDegree = 0;
        this.nodeColor = Color.LIGHTGRAY;
        this.neighbors = new ArrayList<>();
        this.neighborsNodes = new ArrayList<>();
        this.circle = new Circle(x, y, 10, Color.LIGHTGRAY);
        this.x = x;
        this.y = y;
    }

    // Constructor without specifying coordinates (assigns random coordinates)
    public Node(int id) {
        this(id, Math.random() * 750, Math.random() * 550); // Random x and y coordinates for window size
    }

    // Add a neighbor to the node
    public void addNeighbor(int neighborId) {
        if (!neighbors.contains(neighborId)) {
            neighbors.add(neighborId);
            degree++;
        }
    }

    public void addNeighborNode(Node neighborNode) {
        neighborsNodes.add(neighborNode);
    }

    // Method to set coordinates
    public void setCoordinates(double x, double y) {
        this.x = x;
        this.y = y;
        this.circle.setCenterX(x);
        this.circle.setCenterY(y);
    }


    // Methods to get coordinates
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Method to set color
    public void setNodeColor(Color nodeColor) {
        this.nodeColor = nodeColor;
    }

    public Color getNodeColor() {
        return nodeColor;
    }

    public ArrayList<Node> getNeighborsNodes() {
        return neighborsNodes;
    }

    // Method to set color using an int (e.g., 0xFF0000 for red)
    public void setColorFromInt(int color) {
        this.color = color;
    }

    // Method to get the current color as int
    public int getColorAsInt() {
        return color;
    }

    public int getId() {
        return id;
    }
}
