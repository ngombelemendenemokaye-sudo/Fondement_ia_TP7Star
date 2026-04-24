package Algorithme_Aetoil;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Graph graph = new Graph();
        
        graph.addNode("Tunis", 400);
        graph.addNode("Sousse", 300);
        graph.addNode("Kairouan", 250);
        graph.addNode("Sfax", 230);
        graph.addNode("Gafsa", 100);
        graph.addNode("Tozeur", 0);
        graph.addNode("Gabes", 180);
        graph.addNode("El_Kef", 320);

        
        graph.addEdge("Tunis", "Sousse", 140);
        graph.addEdge("Tunis", "Kairouan", 160);
        graph.addEdge("Sousse", "Kairouan", 90);
        graph.addEdge("Sousse", "Sfax", 130);
        graph.addEdge("Kairouan", "Gafsa", 200);
        graph.addEdge("Sfax", "Gafsa", 150);
        graph.addEdge("Gafsa", "Tozeur", 90);
        graph.addEdge("Sfax", "Gabes", 75);
        graph.addEdge("Gabes", "Gafsa", 130);
        graph.addEdge("Tunis", "El_Kef", 170);
        graph.addEdge("El_Kef", "Kairouan", 110);

    
        System.out.println("=== Mini GPS Tunisie ===");
        System.out.println("1. Continuer");
        System.out.println("2. Quitter");
        int choix = sc.nextInt();
        if (choix == 2) {
            System.out.println("Au revoir !");
            return;
        }

        System.out.println("Choisissez la ville de départ : " + graph.nodes.keySet());
        String start = sc.next();
        System.out.println("Choisissez la ville d'arrivée : " + graph.nodes.keySet());
        String goal = sc.next();

        List<Node> path = AStar.search(graph, start, goal);
        if (path != null) {
            System.out.println("Chemin optimal : ");
            for (Node n : path) System.out.print(n.name + " > ");
            System.out.println("\nCoût total : " + path.get(path.size()-1).g);
        } else {
            System.out.println("Aucun chemin trouvé.");
        }
    }
}

