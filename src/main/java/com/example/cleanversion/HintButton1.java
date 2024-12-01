package com.example.cleanversion;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Consumer;
import javafx.scene.layout.VBox;


public class HintButton1 {
    public static void applyHint1(){
        boolean existsHint = false;
        for(Node checkNode : GraphDisplay.graph.nodes){
            if(checkNode.circle.getFill().equals(Color.YELLOW)) {
                existsHint = true;
                break;}
        }
        if (GraphDisplay.randomOrder == false && !existsHint) {

            // Hint for game mode 1
            System.out.println("Hint game mode 1");
            ArrayList<Node> uncoloredNodes = new ArrayList<>();
            for (Node node : GraphDisplay.graph.nodes) {
                if (node.nodeColor.equals(Color.LIGHTGRAY)) {
                    uncoloredNodes.add(node);
                }
            }
            // finding uncolored node with highest saturation degree
            Node hintNode = uncoloredNodes.get(0);
            for(Node node : uncoloredNodes) {
                if(node.saturationDegree>hintNode.saturationDegree) {
                    hintNode = node;
                }
            }

            // highlighting the node and edge with the highest saturation degree

                // highlight node in yellow
            hintNode.circle.setStroke(Color.YELLOW);
            hintNode.circle.setStrokeWidth(3);

            GraphDisplay.statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: black;-fx-font-weight: bold;-fx-padding: 10;-fx-font-size: 20");
            GraphDisplay.statusLabel.setText("Hint : Color the outlined node");
        }

    }


}

