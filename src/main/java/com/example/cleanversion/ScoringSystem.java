package com.example.cleanversion;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.paint.Color;

public class ScoringSystem {
    // current score
    public static IntegerProperty score = new SimpleIntegerProperty(0);
    // access score
    public static IntegerProperty scoreProperty() {
        return score;
    }
    public static void updateScore() {
        int coloredNodes = 0;
        var usedColors = GraphDisplay.usedColors;
        // count colored nodes
        for (Node node : GraphDisplay.graph.nodes) {
            if (!node.getNodeColor().equals(Color.LIGHTGRAY)) {
                coloredNodes++;
            }
        }
        // +100 points per node
        int baseScore = coloredNodes * 100;
        // time penalty in seconds
        int timePenalty = (int) (GraphDisplay.timePassed / 1000);
        int finalScore = baseScore - timePenalty;
        finalScore = Math.max(finalScore, 0);
        // color penalty
        int excessColors = usedColors.size() - GraphDisplay.graph.chromaticNumber;
        if (excessColors > 0) {
            finalScore -= 50 * excessColors;
        }
        // update the score
        score.set(finalScore);
    }

}
