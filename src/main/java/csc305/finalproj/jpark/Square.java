package csc305.finalproj.jpark;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.util.ArrayList;

/**
 * Represents a file in the folder
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class Square {
    private String filePath;
    private String fileName;
    private Color color;
    private boolean isJava;
    private int lines;
    private String content;
    private ArrayList<String> relationshipConnections;
    private int abstractness;
    private double instability;

    public Square(String filePath) {
        this.filePath = filePath;
        String[] splitFilePath = this.filePath.trim().split("/");
        fileName = splitFilePath[splitFilePath.length - 1];
        color = Color.black;
        isJava = checkIsJavaFile();
        lines = 0;
        content = new String();
        relationshipConnections = new ArrayList<>();
        abstractness = 0;
        instability = 0;
    }

    public void draw(Graphics g, int x, int y, int size) {
        setColor();

        if (this.isJava) { // .java files looks different
            g.setColor(this.color);
            g.fillRect(x, y, size, size);
        } else { // files not .java
            g.setColor(Color.gray);
            g.fillRect(x, y, size, size);
        } // no directories
        g.setColor(Color.black);
        g.drawRect(x, y, size, size);

        // Display file name in the middle of the square
        // Overlap happens if file name too long
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(this.fileName);
        int textHeight = fm.getAscent();
        int textX = x + (size - textWidth) / 2;
        int textY = y + (size - textHeight) / 2 - fm.getDescent();
        g.drawString(fileName, textX, textY);
    }

    private void setColor() {
        ArrayList<Square> javaSquares = Repository.getInstance().getJavaSquares();
        int highestLineCount = 0;
        for (Square square : javaSquares) {
            if (square.getLines() > highestLineCount) {
                highestLineCount = square.getLines();
            }
        }
        int firstSplit = highestLineCount / 3;
        int secondSplit = firstSplit * 2;

        if (lines <= firstSplit) {
            color = Color.green;
        } else if (lines <= secondSplit) {
            color = Color.yellow;
        } else {
            color = Color.red;
        }
    }

    private boolean checkIsJavaFile() {
        if (fileName.endsWith(".java")) {
            return true;
        }
        return false;
    }

    public String getFileName() {
        return fileName;
    }

    public boolean getIsJava() {
        return isJava;
    }

    public void setLines(int lines) {
        this.lines = lines;
    }

    public int getLines() {
        return lines;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void addRelationshipConnection(String name) {
        relationshipConnections.add(name);
    }

    public ArrayList<String> getRelationshipConnections() {
        return relationshipConnections;
    }

    public void setAbstractness(int abstractness) {
        this.abstractness = abstractness;
    }

    public int getAbstractness() {
        return abstractness;
    }

    public void setInstability(int connectionIn, int connectionOut) {
        instability = ((double) connectionOut) / (connectionIn + connectionOut);
    }

    public double getInstability() {
        return instability;
    }
}
