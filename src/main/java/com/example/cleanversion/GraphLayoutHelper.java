package com.example.cleanversion;

import java.util.List;

public class GraphLayoutHelper {

    public static void centerGraph(List<Node> nodes, double canvasWidth, double canvasHeight) {
        // Calculate the centroid of the graph
        double totalX = 0;
        double totalY = 0;
        for (Node node : nodes) {
            totalX += node.x;
            totalY += node.y;
        }

        double centroidX = totalX / nodes.size();
        double centroidY = totalY / nodes.size();

        // Calculate the translation needed to center the graph
        double offsetX = (canvasWidth / 2) - centroidX;
        double offsetY = (canvasHeight / 2) - centroidY;

        // Apply translation to all nodes
        for (Node node : nodes) {
            node.x += offsetX;
            node.y += offsetY;
        }
    }

    public static void applyForceDirectedLayout(List<Node> nodes, List<ColEdge> edges) {
        final double repulsionFactor = 20000;
        final double attractionFactor = 0.05;
        final double damping = 0.85;
        final double minDistance = 60;
        final double maxDisplacement = 15;

        for (int i = 0; i < 2000; i++) {
            for (Node node : nodes) {
                double fx = 0, fy = 0;

                // Repulsive forces
                for (Node other : nodes) {
                    if (node != other) {
                        double dx = node.x - other.x;
                        double dy = node.y - other.y;
                        double distance = Math.sqrt(dx * dx + dy * dy);

                        if (distance < minDistance) {
                            distance = minDistance;
                        }

                        double force = repulsionFactor / (distance * distance);
                        fx += force * dx / distance;
                        fy += force * dy / distance;
                    }
                }

                // Attractive forces
                for (ColEdge edge : edges) {
                    if (edge.u == node.id || edge.v == node.id) {
                        Node other = nodes.get(edge.u == node.id ? edge.v : edge.u);
                        double dx = node.x - other.x;
                        double dy = node.y - other.y;
                        double distance = Math.sqrt(dx * dx + dy * dy);

                        double force = attractionFactor * (distance - minDistance);
                        fx -= force * dx / distance;
                        fy -= force * dy / distance;
                    }
                }

                // Apply forces with damping
                double dx = fx * damping;
                double dy = fy * damping;

                // Limit displacement
                if (Math.abs(dx) > maxDisplacement) dx = Math.signum(dx) * maxDisplacement;
                if (Math.abs(dy) > maxDisplacement) dy = Math.signum(dy) * maxDisplacement;

                // Update node positions
                node.x += dx;
                node.y += dy;
            }
        }
    }
}
