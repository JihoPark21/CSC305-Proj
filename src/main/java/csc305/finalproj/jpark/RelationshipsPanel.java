package csc305.finalproj.jpark;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JPanel;

/**
 * Panel to show aggregation and dependency injections between files
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class RelationshipsPanel extends JPanel implements PropertyChangeListener {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        int radius = 200;
        Map<String, Point> positions = new HashMap<>();
        ArrayList<Square> javaSquares = Repository.getInstance().getJavaSquares();
        int squareSize = computeSquareSize(javaSquares.size(), radius);

        for (int i = 0; i < javaSquares.size(); i++) {
            double angle = 2 * Math.PI * i / javaSquares.size();
            int x = centerX + (int) (radius * Math.cos(angle) - squareSize / 2);
            int y = centerY + (int) (radius * Math.sin(angle) - squareSize / 2);

            positions.put(javaSquares.get(i).getFileName(),
                    new Point(x + squareSize / 2, y + squareSize / 2));
            javaSquares.get(i).draw(g, x, y, squareSize);
        }

        g.setColor(Color.black);
        for (Square square : javaSquares) {
            Point from = positions.get(square.getFileName());
            for (String connection : square.getRelationshipConnections()) {
                Point to = positions.get(connection);
                if (to != null) {
                    g.drawLine(from.x, from.y, to.x, to.y);
                }
            }
        }
    }

    private int computeSquareSize(int nSquares, int radius) {
        double arcLength = (2 * Math.PI * radius) / nSquares;
        return (int) (arcLength * 0.6);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        repaint();
    }

}
