package Algorithme_Aetoil;

import java.io.*;
import java.util.*;

public class Graph {
    Map<String, Node> nodes = new HashMap<>();
    Map<Node, List<Edge>> adjList = new HashMap<>();
    Map<String, Double> heuristics = new HashMap<>();

    public Node addNode(String name, double h) {
        Node n = nodes.get(name);
        if (n == null) {
            n = new Node(name);
            heuristics.put(name, h);
            nodes.put(name, n);
            adjList.put(n, new ArrayList<>());
        }
        return n;
    }

    public void addEdge(String from, String to, double cost) {
        Node n1 = nodes.get(from);
        Node n2 = nodes.get(to);
        if (n1 != null && n2 != null) {
            adjList.get(n1).add(new Edge(n1, n2, cost));
            adjList.get(n2).add(new Edge(n2, n1, cost));
        }
    }

    public Node getNode(String name) {
        return nodes.get(name);
    }

    public double getHeuristic(String name) {
        return heuristics.getOrDefault(name, 0.0);
    }

    public void loadFromCSV(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
            	
                if (line.startsWith("#") || line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length < 4) continue;

                String srcName = parts[0].trim();
                String destName = parts[1].trim();
                double distance = Double.parseDouble(parts[2].trim());
                double heuristic = Double.parseDouble(parts[3].trim());
                
                Node src = addNode(srcName, heuristic);
                Node dest = null;

                if (!destName.isEmpty()) {
                    dest = addNode(destName, getHeuristic(destName));
                    addEdge(srcName, destName, distance);
                }
            }
            System.out.println("✅ Graphe chargé depuis " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
