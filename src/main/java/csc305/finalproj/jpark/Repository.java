package csc305.finalproj.jpark;

import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Stores all the files in fileSquares
 * Stores all java files in javaSquares
 * Stores all the java class names in javaClassNames
 * Has the uml string for PlantUml and a way to build it
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class Repository extends PropertyChangeSupport {
    private static Repository instance;
    private ArrayList<Square> fileSquares;
    private ArrayList<Square> javaSquares;
    private ArrayList<String> javaClassNames;
    private StringBuilder umlBuilder;
    private String umlString;

    private Repository() {
        super(new Object());
        fileSquares = new ArrayList<>();
        javaSquares = new ArrayList<>();
        javaClassNames = new ArrayList<>();
        umlBuilder = new StringBuilder();
        umlBuilder.append("@startuml\n" +
                "!pragma layout smetana\n");
        umlString = new String();
    }

    public static Repository getInstance() {
        if (instance == null) {
            instance = new Repository();
        }
        return instance;
    }

    public void addFileSquare(Square square) {
        fileSquares.add(square);
        addJavaSquare(square);
    }

    public void fire() {
        firePropertyChange("javaSquares", false, true);
    }

    private void addJavaSquare(Square square) {
        if (square.getIsJava()) {
            javaSquares.add(square);
        }
    }

    public void addJavaClassName(String name) {
        javaClassNames.add(name);
    }

    public ArrayList<Square> getFileSquares() {
        return fileSquares;
    }

    public ArrayList<Square> getJavaSquares() {
        return javaSquares;
    }

    public ArrayList<String> getJavaClassNames() {
        return javaClassNames;
    }

    public void addToUmlBuilder(String umlComponent) {
        umlBuilder.append(umlComponent + "\n");
    }

    public void completeUmlString() {
        umlBuilder.append("@enduml");

        String[] splitUmlString = umlBuilder.toString().split("\n");
        Set<String> uniqueConnections = new LinkedHashSet<>();
        for (String connection : splitUmlString) {
            uniqueConnections.add(connection);
        }

        firePropertyChange("umlBuilder", false, true);
        umlString = String.join("\n", uniqueConnections);
    }

    public String getUmlString() {
        return umlString;
    }

    public void clearData() {
        if (fileSquares != null) {
            fileSquares.clear();
        }

        if (javaSquares != null) {
            javaSquares.clear();
        }

        if (javaClassNames != null) {
            javaClassNames.clear();
        }

        umlBuilder.setLength(0);
        umlBuilder.append("@startuml\n" +
                "!pragma layout smetana\n");
    }
}
