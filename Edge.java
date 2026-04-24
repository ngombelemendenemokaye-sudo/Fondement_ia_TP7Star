package Algorithme_Aetoil;

public class Edge {
    Node from;
    Node to;
    double cost;

    public Edge(Node from, Node to, double cost) {
        this.from = from;
        this.to = to;
        this.cost = cost;
    }
}

