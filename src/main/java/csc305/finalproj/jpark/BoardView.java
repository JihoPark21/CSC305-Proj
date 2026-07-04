package csc305.finalproj.jpark;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Creates all the different elements of the Frame
 * JTree, JTabbedPane, the url bar and button, and the status bar
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class BoardView extends JPanel {
    @SuppressWarnings("unused")
    private static final Logger log = LoggerFactory.getLogger(ClassDiagramPanel.class);

    private JTextField urlTextField = new JTextField();
    private JButton urlSubmitButton = new JButton("OK");
    private String rootFolder;
    private JTree explorerTree = new JTree();
    private JScrollPane explorerPanel = new JScrollPane(explorerTree);

    public JPanel createNorthPanel() {
        JPanel northPanel = new JPanel();

        BorderLayout layout = new BorderLayout();
        northPanel.setLayout(layout);
        northPanel.add(urlTextField, BorderLayout.CENTER);
        northPanel.add(urlSubmitButton, BorderLayout.EAST);

        return northPanel;
    }

    public JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        JTabbedPane tabPanel = new JTabbedPane();

        this.explorerTree.setVisible(false);
        this.explorerTree.setShowsRootHandles(true);
        this.explorerPanel.setPreferredSize(new Dimension(150, 0));

        GridPanel grid = new GridPanel();
        RelationshipsPanel relationships = new RelationshipsPanel();
        ClassDiagramPanel diagram = new ClassDiagramPanel();
        JScrollPane diagramPane = new JScrollPane(diagram);
        MetricsPanel metrics = new MetricsPanel();
        tabPanel.addTab("Grid", grid);
        tabPanel.addTab("Relationships", relationships);
        tabPanel.addTab("Class Diagram", diagramPane);
        tabPanel.addTab("Metrics", metrics);

        Repository.getInstance().addPropertyChangeListener(grid);
        Repository.getInstance().addPropertyChangeListener(relationships);
        Repository.getInstance().addPropertyChangeListener(diagram);
        Repository.getInstance().addPropertyChangeListener(metrics);

        centerPanel.add(explorerPanel, BorderLayout.WEST);
        centerPanel.add(tabPanel, BorderLayout.CENTER);
        return centerPanel;
    }

    public JPanel createSouthPanel() {
        JPanel southPanel = new StatusPanel();
        southPanel.setPreferredSize(new Dimension(0, 100));
        return southPanel;
    }

    public String getUrl() {
        return urlTextField.getText();
    }

    public void clearTextField() {
        urlTextField.setText("");
    }

    public JButton getSubmitButton() {
        return urlSubmitButton;
    }

    public void setRootFolder(String folder) {
        rootFolder = folder;
    }

    public void treeReady() {
        explorerTree.setVisible(true);
        explorerTree.setShowsRootHandles(true);

        DefaultMutableTreeNode root = new DefaultMutableTreeNode(this.rootFolder);
        DefaultTreeModel treeModel = new DefaultTreeModel(root);

        ArrayList<Square> squares = Repository.getInstance().getFileSquares();
        if (squares != null) {
            for (Square square : squares) {
                root.add(new DefaultMutableTreeNode(square.getFileName()));
            }
        }

        explorerTree.setModel(treeModel);
        treeModel.reload();
    }
}
