package com.example.cleanversion;

import java.util.ArrayList;
import java.util.Random;

public class GraphGenerator {
    public static Graph generateGraph(int numNodes, int numEdges ){
        Graph graph= new Graph();
        Random random = new Random();


        //generate nodes with coordinates in a circular layout
        double centerX = 200; //
        double centerY = 100;
        double radius = 20;

        for (int i = 0; i < numNodes; i++) {
            //calculate coordinates for each node in the circle
            double x=550;
            double y=550;
            if(numEdges>numNodes+1){
            double angle = 2 * Math.PI * i / numNodes;
            x = centerX + radius * Math.cos(angle);
            y = centerY + radius * Math.sin(angle);
            graph.addNode(new Node(i, x, y));
            }
            else{
            x = x+(i*3);
            y = y=(i*3);
                graph.addNode(new Node(i, x, y));
            }

        }

        // generate edges randomly
        ArrayList<ColEdge> edgeList = new ArrayList<>();
        for(int i = 0; i < numNodes-1; i++){
            int firstNodeNumber = i;
            int secondNodeNumber = firstNodeNumber + 1;
            edgeList.add(new ColEdge(firstNodeNumber, secondNodeNumber));
            graph.nodes.get(firstNodeNumber).addNeighbor(secondNodeNumber);
            graph.nodes.get(secondNodeNumber).addNeighbor(firstNodeNumber);
            graph.nodes.get(firstNodeNumber).addNeighborNode(graph.nodes.get(secondNodeNumber));
            graph.nodes.get(secondNodeNumber).addNeighborNode(graph.nodes.get(firstNodeNumber));
            graph.nodes.get(firstNodeNumber).degree++;
            graph.nodes.get(secondNodeNumber).degree++;
        }
        while (edgeList.size() < numEdges) {
            int u = random.nextInt(numNodes);
            int v = random.nextInt(numNodes);

            // avoid self loops and duplicate edges
            if (u != v && !edgeList.contains(new ColEdge(u, v)) && !edgeList.contains(new ColEdge(v, u))) {
                edgeList.add(new ColEdge(u, v));
                graph.nodes.get(u).addNeighbor(v);
                graph.nodes.get(v).addNeighbor(u);
                graph.nodes.get(u).degree++;
                graph.nodes.get(v).degree++;
                graph.nodes.get(u).addNeighborNode(graph.nodes.get(v));
                graph.nodes.get(v).addNeighborNode(graph.nodes.get(u));
            }
        }

        // add edges to the graph
        for (ColEdge edge : edgeList) {
            graph.addEdge(edge);
        }

        return graph;
    }

    public static void generateGraph(Graph graph){
        int numNodes = graph.nodes.size();
        int numEdges = graph.edges.size();
        Random random = new Random();

        // Step 1: Generate Nodes with coordinates in a circular layout
        double centerX = 400; // Center of the circle
        double centerY = 300;
        double radius = 400;  // Radius of the circle

        for (int i = 0; i < numNodes; i++) {
            // Calculate coordinates for each node in the circle
            double angle = 2 * Math.PI * i / numNodes;
            double x = centerX + radius * Math.cos(angle);
            double y = centerY + radius * Math.sin(angle);
            graph.nodes.get(i).x =x;
            graph.nodes.get(i).y =y;
        }

        // Step 2: Generate Edges randomly
        ArrayList<ColEdge> edgeList = new ArrayList<>();
        while (edgeList.size() < numEdges) {
            int u = random.nextInt(numNodes);
            int v = random.nextInt(numNodes);

            // Avoid self-loops and duplicate edges
            if (u != v && !edgeList.contains(new ColEdge(u, v)) && !edgeList.contains(new ColEdge(v, u))) {
                edgeList.add(new ColEdge(u, v));
            }
        }

        // Add edges to the graph
        for (ColEdge edge : edgeList) {
            graph.addEdge(edge);
        }
    }
}