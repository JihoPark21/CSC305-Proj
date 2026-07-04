package csc305.finalproj.jpark;

import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;

/**
 * Provided by Professor Gonzalez-Sanchez
 * Appender for logback.xml
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class TextAreaAppender extends AppenderBase<ILoggingEvent> {
    private static JTextArea textArea;

    public static void setTextArea(JTextArea statusTextArea) {
        textArea = statusTextArea;
    }

    @Override
    protected void append(ILoggingEvent event) {
        if (textArea == null) {
            return;
        }
        SwingUtilities.invokeLater(() -> {
            textArea.append(event.getFormattedMessage() + "\n");
            textArea.setCaretPosition(textArea.getDocument().getLength());
        });
    }
}
