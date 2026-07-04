package csc305.finalproj.jpark;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import javax.swing.JPanel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.sourceforge.plantuml.FileFormat;
import net.sourceforge.plantuml.FileFormatOption;
import net.sourceforge.plantuml.SourceStringReader;

/**
 * Panel that displays the uml class diagram
 * Uses PlantUML to create the diagram
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class ClassDiagramPanel extends JPanel implements PropertyChangeListener {
    private static final Logger log = LoggerFactory.getLogger(ClassDiagramPanel.class);

    private BufferedImage diagramImage;

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        processDiagramImage();
        if (diagramImage != null) {
            g.drawImage(diagramImage, 0, 0, this);
        }
    }

    private void processDiagramImage() {
        String umlString = Repository.getInstance().getUmlString();
        try {
            SourceStringReader reader = new SourceStringReader(umlString);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            reader.outputImage(outputStream, new FileFormatOption(FileFormat.PNG));
            outputStream.close();
            diagramImage = javax.imageio.ImageIO.read(
                    new java.io.ByteArrayInputStream(outputStream.toByteArray()));
        } catch (IOException e) {
            log.error(e.getMessage());
        }
    }

    @Override
    public Dimension getPreferredSize() {
        if (diagramImage != null) {
            return new Dimension(diagramImage.getWidth(), diagramImage.getHeight());
        }
        return super.getPreferredSize();
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        repaint();
    }

}
