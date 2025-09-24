package com.example.cleanversion;

import java.util.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Node {
    public int id;
    public int degree;
    public int saturationDegree;
    public int color;
    public Color nodeColor;
    public ArrayList<Integer> neighbors;
    public ArrayList<Node> neighborsNodes;
    Circle circle;

    public double x;
    public double y;


    // constructor with specific coordinates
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

    // constructor without specifying coordinates (assigns random coordinates)
    public Node(int id) {
        this(id, Math.random() * 750, Math.random() * 550);
    }


    public void addNeighbor(int neighborId) {
        if (!neighbors.contains(neighborId)) {
            neighbors.add(neighborId);
            degree++;
        }
    }

    public void addNeighborNode(Node neighborNode) {
        neighborsNodes.add(neighborNode);
    }


    public void setCoordinates(double x, double y) {
        this.x = x;
        this.y = y;
        this.circle.setCenterX(x);
        this.circle.setCenterY(y);
    }



    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }


    public void setNodeColor(Color nodeColor) {
        this.nodeColor = nodeColor;
    }

    public Color getNodeColor() {
        return nodeColor;
    }

    public ArrayList<Node> getNeighborsNodes() {
        return neighborsNodes;
    }

    public int getId() {
        return id;
    }
}
