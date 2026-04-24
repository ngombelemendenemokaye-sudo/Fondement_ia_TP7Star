package Algorithme_Aetoil;

public class Node implements Comparable<Node> {
    String name;
    double g; 
    double h; 
    double f; 
    Node parent;

    public Node(String name) {
        this.name = name;
        this.g = Double.MAX_VALUE;
        this.h = 0;
        this.f = Double.MAX_VALUE;
        this.parent = null;
    }

    public void updateCosts(double g, double h, Node parent) {
        this.g = g;
        this.h = h;
        this.f = g + h;
        this.parent = parent;
    }

    @Override
    public int compareTo(Node other) {
        return Double.compare(this.f, other.f);
    }

    @Override
    public String toString() {
        return name + " (g=" + g + ", h=" + h + ", f=" + f + ")";
    }
}

