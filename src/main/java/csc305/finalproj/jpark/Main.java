package csc305.finalproj.jpark;

import javax.swing.JFrame;

/**
 * Main frame of the program
 * Connects the BoardView with the BoardHandler
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class Main extends JFrame {
    public static void main(String[] args) {
        Main main = new Main();
        main.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        main.setSize(800, 800);
        main.setLocationRelativeTo(null);
        main.setVisible(true);
    }

    public Main() {
        super("Github Visualizer 305");
        BoardView boardView = new BoardView();
        BoardHandler boardHandler = new BoardHandler(boardView);
        add(boardHandler);
    }
}