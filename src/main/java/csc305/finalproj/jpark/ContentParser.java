package csc305.finalproj.jpark;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.expr.ObjectCreationExpr;
import com.github.javaparser.ast.type.ClassOrInterfaceType;

/**
 * Parses the java files
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class ContentParser implements Runnable {

    private void getAllClasses() {
        ArrayList<Square> javaSquares = Repository.getInstance().getJavaSquares();
        for (Square square : javaSquares) {
            int targetIndex = square.getFileName().indexOf(".");
            String className = square.getFileName().substring(0, targetIndex);
            Repository.getInstance().addJavaClassName(className);
        }
    }

    private void parseRelationships() {
        ArrayList<Square> javaSquares = Repository.getInstance().getJavaSquares();
        ArrayList<String> allClasses = Repository.getInstance().getJavaClassNames();
        JavaParser parser = new JavaParser();

        for (Square square : javaSquares) {
            Optional<CompilationUnit> result = parser.parse(square.getContent()).getResult();
            if (result.isPresent()) {
                CompilationUnit compilationUnit = result.get();

                List<ClassOrInterfaceDeclaration> classDeclarations = compilationUnit
                        .findAll(ClassOrInterfaceDeclaration.class);
                for (ClassOrInterfaceDeclaration classDeclaration : classDeclarations) {
                    for (FieldDeclaration field : classDeclaration.getFields()) {
                        for (VariableDeclarator variable : field.getVariables()) {
                            for (String aClass : allClasses) {
                                if (aClass.equals(variable.getTypeAsString())) {
                                    square.addRelationshipConnection(aClass + ".java");
                                }
                            }
                        }
                    }

                    for (MethodDeclaration method : classDeclaration.getMethods()) {
                        for (Parameter parameter : method.getParameters()) {
                            for (String aClass : allClasses) {
                                if (aClass.equals(parameter.getTypeAsString())) {
                                    square.addRelationshipConnection(aClass + ".java");
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void parseClassesForUmlString() {
        ArrayList<Square> javaSquares = Repository.getInstance().getJavaSquares();
        JavaParser parser = new JavaParser();

        for (Square square : javaSquares) {
            Optional<CompilationUnit> result = parser.parse(square.getContent()).getResult();
            if (result.isPresent()) {
                CompilationUnit compilationUnit = result.get();

                List<ClassOrInterfaceDeclaration> classDeclarations = compilationUnit
                        .findAll(ClassOrInterfaceDeclaration.class);
                for (ClassOrInterfaceDeclaration classDeclaration : classDeclarations) {
                    String className = classDeclaration.getNameAsString();
                    String modifiedClassName = new String();

                    if (classDeclaration.isAbstract()) {
                        modifiedClassName = "abstract class " + className;
                        Repository.getInstance().addToUmlBuilder(modifiedClassName);
                        square.setAbstractness(1);
                    } else if (classDeclaration.isInterface()) {
                        modifiedClassName = "interface " + className;
                    } else {
                        modifiedClassName = "class " + className;
                    }
                    Repository.getInstance().addToUmlBuilder(modifiedClassName);
                }
            }
        }
    }

    private void parseRelationsForUmlString() {
        ArrayList<String> allClasses = Repository.getInstance().getJavaClassNames();
        ArrayList<Square> javaSquares = Repository.getInstance().getJavaSquares();
        JavaParser parser = new JavaParser();

        for (Square square : javaSquares) {
            Optional<CompilationUnit> result = parser.parse(square.getContent()).getResult();
            if (result.isPresent()) {
                CompilationUnit compilationUnit = result.get();
                List<ClassOrInterfaceDeclaration> classDeclarations = compilationUnit
                        .findAll(ClassOrInterfaceDeclaration.class);

                for (ClassOrInterfaceDeclaration classDeclaration : classDeclarations) {
                    String className = classDeclaration.getNameAsString();

                    for (ClassOrInterfaceType extendedType : classDeclaration.getExtendedTypes()) {
                        String parent = extendedType.getNameAsString();
                        if (allClasses.contains(parent)) {
                            Repository.getInstance()
                                    .addToUmlBuilder(className + " --|> " + parent);
                        }
                    }

                    for (ClassOrInterfaceType implementsType : classDeclaration
                            .getImplementedTypes()) {
                        String realize = implementsType.getNameAsString();
                        if (allClasses.contains(realize)) {
                            Repository.getInstance()
                                    .addToUmlBuilder(className + " ..|> " + realize);
                        }
                    }

                    for (FieldDeclaration field : classDeclaration.getFields()) {
                        String type = field.getElementType().asString();

                        if (allClasses.contains(type)) {
                            boolean initialized = false;
                            for (var variable : field.getVariables()) {
                                if (variable.getInitializer().isPresent()) {
                                    initialized = true;
                                    break;
                                }
                            }

                            if (initialized) {
                                Repository.getInstance()
                                        .addToUmlBuilder(className + " *-- " + type);
                            } else {
                                Repository.getInstance()
                                        .addToUmlBuilder(className + " o-- " + type);
                            }

                        }
                    }

                    for (var constructor : classDeclaration.getConstructors()) {
                        List<ObjectCreationExpr> creations = constructor
                                .findAll(ObjectCreationExpr.class);
                        for (ObjectCreationExpr creation : creations) {
                            String createdType = creation.getType().getNameAsString();
                            if (allClasses.contains(createdType) && !createdType.equals(className)) {
                                Repository.getInstance()
                                        .addToUmlBuilder(className + " --> " + createdType);
                            }
                        }
                    }

                    for (MethodDeclaration method : classDeclaration.getMethods()) {
                        for (var parameter : method.getParameters()) {
                            String parameterType = parameter.getTypeAsString();
                            if (allClasses.contains(parameterType) && !parameterType
                                    .equals(className)) {
                                Repository.getInstance()
                                        .addToUmlBuilder(className + " ..> " + parameterType);
                            }
                        }

                        if (method.getType().isClassOrInterfaceType()) {
                            String returnType = method.getType().asClassOrInterfaceType()
                                    .getNameAsString();
                            if (allClasses.contains(returnType) && !returnType.equals(className)) {
                                Repository.getInstance()
                                        .addToUmlBuilder(className + " ..> " + returnType);
                            }
                        }

                        List<ObjectCreationExpr> localCreations = method
                                .findAll(ObjectCreationExpr.class);
                        for (ObjectCreationExpr creation : localCreations) {
                            String createdType = creation.getType().getNameAsString();
                            if (allClasses.contains(createdType) && !createdType.equals(className)) {
                                Repository.getInstance()
                                        .addToUmlBuilder(className + " --> " + createdType);
                            }
                        }
                    }
                }
            }
        }
    }

    private void parseForMetrics() {
        ArrayList<Square> javaSquares = Repository.getInstance().getJavaSquares();
        ArrayList<String> allClasses = Repository.getInstance().getJavaClassNames();
        Map<String, Boolean> abstractness = new HashMap<>();
        Map<String, Integer> incoming = new HashMap<>();
        Map<String, Integer> outgoing = new HashMap<>();
        String[] splitUmlLines = Repository.getInstance().getUmlString().split("\n");

        for (String className : allClasses) {
            abstractness.put(className, false);
            incoming.put(className, 0);
            outgoing.put(className, 0);
        }

        for (String line : splitUmlLines) {
            line.trim();

            if (line.startsWith("abstract") || line.startsWith("class ")
                    || line.startsWith("interface")) {
                boolean isAbstract = line.startsWith("abstract")
                        || line.startsWith("interface");
                String name = line.replace("class", "")
                        .replace("abstract", "")
                        .replace("interface", "")
                        .trim();
                if (abstractness.containsKey(name)) {
                    abstractness.put(name, isAbstract);
                }
            }

            String[] arrows = { "-->", "..>", "--|>", "..|>", "*--", "o--" };
            for (String arrow : arrows) {
                int index = line.indexOf(arrow);
                if (index != -1) {
                    String from = line.substring(0, index).trim();
                    String to = line.substring(index + arrow.length()).trim();

                    outgoing.put(from, outgoing.getOrDefault(from, 0) + 1);
                    incoming.put(to, incoming.getOrDefault(to, 0) + 1);

                    break;
                }
            }

            for (Square square : javaSquares) {
                String name = square.getFileName();

                square.setAbstractness(abstractness.getOrDefault(name, false) ? 1 : 0);
                int in = incoming.getOrDefault(name, 0);
                int out = outgoing.getOrDefault(name, 0);
                square.setInstability(in, out);
            }
        }
    }

    private void parseClassDiagram() {
        parseClassesForUmlString();
        parseRelationsForUmlString();
        Repository.getInstance().completeUmlString();
        parseForMetrics();
    }

    @Override
    public void run() {
        if (Repository.getInstance().getJavaSquares() != null) {
            getAllClasses();
            parseRelationships();
            parseClassDiagram();
        }
    }
}
