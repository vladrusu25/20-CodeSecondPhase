package com.example.cleanversion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileGraphReader {

    public final static boolean DEBUG = false;

    public final static String COMMENT = "//";

    public static void readFromFile(String inputfile, Graph graph) {
        int n = -1;
        int m = -1;

        try {
            FileReader fr = new FileReader(inputfile);
            try (BufferedReader br = new BufferedReader(fr)) {
                String record = new String();

                // Read lines until we find a line that doesn't start with //
                while ((record = br.readLine()) != null) {
                    if (record.startsWith("//"))
                        continue;
                    break; // Saw a line that did not start with a comment -- time to start reading the
                    // data in!
                }

                if (record.startsWith("VERTICES = ")) {
                    n = Integer.parseInt(record.substring(11));
                    if (DEBUG)
                        System.out.println(COMMENT + " Number of vertices = " + n);
                }

                for(int i=0;i<n;i++){
                    graph.addNode(new Node(i));
                }

                record = br.readLine();

                if (record.startsWith("EDGES = ")) {
                    m = Integer.parseInt(record.substring(8));
                    if (DEBUG)
                        System.out.println(COMMENT + " Expected number of edges = " + m);
                }

                for (int d = 0; d < m; d++) {
                    if (DEBUG)
                        System.out.println(COMMENT + " Reading edge " + (d + 1));
                    record = br.readLine();
                    String data[] = record.split(" ");
                    if (data.length != 2) {
                        System.out.println("Error! Malformed edge line: " + record);
                        System.exit(0);
                    }
                    //add edges to the graph
                    graph.addEdge(new ColEdge(Integer.parseInt(data[0]) - 1,Integer.parseInt(data[1]) - 1));
                    Node node1 =  graph.nodes.get(Integer.parseInt(data[0])-1);
                    Node node2 =  graph.nodes.get(Integer.parseInt(data[1])-1);
                    //increase degree of both nodes from the edge

                    node1.degree++;
                    node2.degree++;
                    node1.addNeighborNode(node2);
                    node2.addNeighborNode(node1);

                    if (DEBUG)
                        System.out.println(COMMENT + " Edge: " + (graph.edges.get(d).u + 1) + " " + (graph.edges.get(d).v + 1));

                }
                int chromatic_number = DSatur.Desatur(graph);
                graph.setChromaticNumber(chromatic_number);
            } catch (NumberFormatException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }

        } catch (IOException ex) {
            // Catch possible IO errors from readLine()
            System.out.println("Error! Problem reading file " + inputfile);
            ex.printStackTrace(); // This will print the full stack trace
            System.exit(0);
        }


    }
}