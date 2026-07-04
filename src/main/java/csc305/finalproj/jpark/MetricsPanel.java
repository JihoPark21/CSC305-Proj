package csc305.finalproj.jpark;

import java.awt.Color;
import java.awt.Graphics;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;

import javax.swing.JPanel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Panel to show the Structural Quality and Metrics of the files
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class MetricsPanel extends JPanel implements PropertyChangeListener {
    @SuppressWarnings("unused")
    private static final Logger log = LoggerFactory.getLogger(MetricsPanel.class);

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        ArrayList<Square> javaSquares = Repository.getInstance().getJavaSquares();

        g.setColor(Color.green);
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.white);
        g.drawLine(0, 0, getWidth(), getHeight());

        int circleDiameter = getWidth() / 2;
        g.fillOval(-circleDiameter / 2, getHeight() - circleDiameter / 2, circleDiameter, circleDiameter);
        g.fillOval(getWidth() - circleDiameter / 2, -circleDiameter / 2, circleDiameter, circleDiameter);

        g.setColor(Color.black);
        g.drawString("Painful", 20, getHeight() - 50);
        g.drawString("Useless", getWidth() - 100, 20);

        g.setColor(Color.black);
        for (Square square : javaSquares) {
            int x = square.getAbstractness() * getWidth();
            int y = (int) (square.getInstability() * getHeight());

            g.fillOval(x, y, 10, 10);
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        repaint();
    }

}
