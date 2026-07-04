package csc305.finalproj.jpark;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JPanel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Controller class
 * Is the main panel that uses view to get all the different viewing elements
 * On clicking the ok button to submit Github url Creates a FileHandler
 * and starts a new thread to parse the raw java code
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class BoardHandler extends JPanel implements ActionListener {
    private static final Logger log = LoggerFactory.getLogger(BoardHandler.class);
    private BoardView view;

    public BoardHandler(BoardView view) {
        this.view = view;
        BorderLayout mainLayout = new BorderLayout();
        setLayout(mainLayout);

        add(view.createNorthPanel(), BorderLayout.NORTH);
        add(view.createCenterPanel(), BorderLayout.CENTER);
        add(view.createSouthPanel(), BorderLayout.SOUTH);

        view.getSubmitButton().addActionListener(this);
    }

    @Override
    @SuppressWarnings("unused")
    public void actionPerformed(ActionEvent event) {
        Repository.getInstance().clearData();

        String url = view.getUrl();
        String[] urlParts = url.trim().split("/");
        view.setRootFolder(urlParts[urlParts.length - 1]);
        FileHandler fileHandler;

        try {
            fileHandler = new FileHandler(url);
        } catch (IOException e) {
            log.error(e.getMessage());
        }

        Repository.getInstance().fire();
        ContentParser parser = new ContentParser();
        Thread parserThread = new Thread(parser);
        parserThread.start();

        view.treeReady();
        view.clearTextField();
    }
}
