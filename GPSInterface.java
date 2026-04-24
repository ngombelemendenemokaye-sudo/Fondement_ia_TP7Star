package Algorithme_Aetoil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GPSInterface extends JFrame {
	
    private JComboBox<String> startBox, goalBox;
    private JButton nextButton, runButton, resetButton;
    private JTextArea outputArea;

    public GPSInterface(Graph graph) {
    	
        setTitle("Mini GPS Tunisie - A*");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3,2));
        startBox = new JComboBox<>(graph.nodes.keySet().toArray(new String[0]));//à faire pour corriger
        goalBox = new JComboBox<>(graph.nodes.keySet().toArray(new String[0]));
        nextButton = new JButton("Suivante");
        runButton = new JButton("Passer");
        resetButton = new JButton("Réinitialiser");
        outputArea = new JTextArea();

        panel.add(new JLabel("Ville départ:"));
        panel.add(startBox);
        panel.add(new JLabel("Ville arrivée:"));
        panel.add(goalBox);
        panel.add(nextButton);
        panel.add(runButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        add(resetButton, BorderLayout.SOUTH);

        runButton.addActionListener(e -> {
            String start = (String) startBox.getSelectedItem();
            String goal = (String) goalBox.getSelectedItem();
            java.util.List<Node> path = AStar.search(graph, start, goal);
            outputArea.setText("Chemin optimal: " + path + "\nCoût: " + path.get(path.size()-1).g);
        });

        resetButton.addActionListener(e -> outputArea.setText(""));
    }

    public static void main(String[] args) {
        Graph graph = new Graph();
        
        // (ajout des villes et routes comme dans Main)
        
        new GPSInterface(graph).setVisible(true);
    }
}

