package com.example.cleanversion;

import java.util.ArrayList;

public class Graph {

    ArrayList<Node> nodes;
    ArrayList<ColEdge> edges;

    int chromaticNumber;

    public Graph(){
        nodes = new ArrayList<Node>();
        edges = new ArrayList<ColEdge>();
        chromaticNumber = 0;
    }

    public Graph(int nodesCount, int edgesCount) {
        this.nodes = new ArrayList<Node>();
        for(int i = 0; i < nodesCount; i++){
            nodes.add(new Node(i));
        }
        this.edges = new ArrayList<ColEdge>();
        this.chromaticNumber =0;
    }

    public void addNode(Node node){
        nodes.add(node);
        System.out.println("Node " + node.id + " added to graph.");
    }

    public void addEdge(ColEdge edge){
        edges.add(edge);
        nodes.get(edge.u).addNeighbor(edge.v);
        nodes.get(edge.v).addNeighbor(edge.u);
    }

    public void setChromaticNumber(int number){
        this.chromaticNumber = number;
    }

    public int getChromaticNumber(){
        return chromaticNumber;
    }

    public int getNodesCount() {
        return nodes.size();
    }

}