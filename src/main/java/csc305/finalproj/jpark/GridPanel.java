package csc305.finalproj.jpark;

import java.awt.Graphics;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;

import javax.swing.JPanel;

/**
 * Panel that displays all the files in the GitHub repository
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class GridPanel extends JPanel implements PropertyChangeListener {
    private int padding = 10;
    private int rows = 0;
    private int cols = 0;
    private int panelWidth = 0;
    private int panelHeight = 0;
    private int squareSize = 0;

    private void calculateOptimalGridSize() {
        int fileSquaresSize = Repository.getInstance().getFileSquares().size();
        double calculateGrid = Math.sqrt(fileSquaresSize);
        if (calculateGrid == 0) {
            return;
        }

        if (calculateGrid == (int) calculateGrid) {
            rows = (int) calculateGrid;
            cols = (int) calculateGrid;
        } else {
            rows = (int) Math.floor(calculateGrid);
            cols = (int) Math.ceil(calculateGrid);

            if (rows * cols < fileSquaresSize) {
                rows++;
            }
        }
    }

    private void calculatePanelSize() {
        panelWidth = getWidth() - (2 * padding);
        panelHeight = getHeight() - (2 * padding);
    }

    private void calculateSquareSize() {
        int cellWidth = panelWidth / cols;
        int cellHeight = panelHeight / rows;
        squareSize = Math.min(cellWidth, cellHeight);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        ArrayList<Square> squares = Repository.getInstance().getFileSquares();

        calculateOptimalGridSize();
        if (rows <= 0 || cols <= 0) {
            return;
        }

        calculatePanelSize();
        if (panelWidth <= 0 || panelHeight <= 0) {
            return;
        }

        calculateSquareSize();
        int totalGridWidth = squareSize * cols;
        int totalGridHeight = squareSize * rows;
        int startX = padding + (panelWidth - totalGridWidth) / 2;
        int startY = padding + (panelHeight - totalGridHeight) / 2;
        int index = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = startX + (col * squareSize);
                int y = startY + (row * squareSize);

                if (index >= squares.size()) {
                    break;
                }
                squares.get(index).draw(g, x, y, squareSize);
                index++;
            }
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        repaint();
    }
}
