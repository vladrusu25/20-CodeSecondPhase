package com.example.cleanversion;


public class Game {
    public static void main(String[] args) {

        Graph graph1 = new Graph();
//        String inputfile ="graph1.txt";
//        FileGraphReader.readFromFile(inputfile,graph1);

        Graph graph2 = new Graph();
        GraphGenerator.generateGraph(graph2);

       // System.out.println(graph2.getChromaticNumber());
    }
}
