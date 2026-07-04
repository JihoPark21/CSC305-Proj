package csc305.finalproj.jpark;

import java.awt.BorderLayout;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * Provided by Professor Gonzalez-Sanchez
 * Panel to show errors
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class StatusPanel extends JPanel {
    private final JTextArea statusTextArea = new JTextArea();

    public StatusPanel() {
        setLayout(new BorderLayout());
        statusTextArea.setEditable(false);
        add(new JScrollPane(statusTextArea), BorderLayout.CENTER);

        TextAreaAppender.setTextArea(statusTextArea);
    }
}
