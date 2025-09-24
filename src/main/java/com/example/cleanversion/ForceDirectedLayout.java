package com.example.cleanversion;

import java.util.List;

public class ForceDirectedLayout {

    public static void applyForceDirectedLayout(List<Node> nodes, List<ColEdge> edges) {
        final double repulsionFactor = 50000;
        final double attractionFactor = 0.05;
        final double damping = 0.85;
        final double minDistance = 100;
        final double maxDisplacement = 50;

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

                // Tentative position update
                double newX = node.x + dx;
                double newY = node.y + dy;

                // Ensure no overlap with other nodes
                for (Node other : nodes) {
                    if (node != other) {
                        double distance = Math.sqrt(
                                Math.pow(newX - other.x, 2) + Math.pow(newY - other.y, 2)
                        );
                        if (distance < minDistance) {
                            // Push the node further away to prevent overlap
                            double angle = Math.atan2(newY - other.y, newX - other.x);
                            newX = other.x + minDistance * Math.cos(angle);
                            newY = other.y + minDistance * Math.sin(angle);
                        }
                    }
                }

                // Final position update
                node.x = newX;
                node.y = newY;
            }
        }
    }
}
