package Algorithme_Aetoil;

import java.util.*;

public class AStar {
    public static List<Node> search(Graph graph, String startName, String goalName) {
        Node start = graph.getNode(startName);
        Node goal = graph.getNode(goalName);

        start.updateCosts(0, graph.getHeuristic(startName), null);

        PriorityQueue<Node> openList = new PriorityQueue<>();
        Set<Node> closedList = new HashSet<>();
        openList.add(start);

        while (!openList.isEmpty()) {
            Node current = openList.poll();
            System.out.println("Nœud courant : " + current);

            if (current.name.equals(goalName)) {
                return reconstructPath(current);
            }

            closedList.add(current);

            for (Edge e : graph.adjList.get(current)) {
                Node neighbor = e.to;
                if (closedList.contains(neighbor)) continue;

                double gNew = current.g + e.cost;
                double hNew = graph.getHeuristic(neighbor.name);

                if (gNew < neighbor.g) {
                    neighbor.updateCosts(gNew, hNew, current);
                    openList.add(neighbor);
                }
            }

            System.out.println("Open list : " + openList);
            System.out.println("Closed list : " + closedList);
        }
        return null;
    }

    private static List<Node> reconstructPath(Node goal) {
        List<Node> path = new ArrayList<>();
        Node current = goal;
        while (current != null) {
            path.add(current);
            current = current.parent;
        }
        Collections.reverse(path);
        return path;
    }
}

