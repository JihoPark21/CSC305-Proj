package csc305.finalproj.jpark;

import java.io.IOException;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.github.cdimascio.dotenv.Dotenv;
import javiergs.tulip.github.*;

/**
 * Handles the connection to GitHub
 * Sets the ArrayList<Square> squares in the Repository
 * 
 * @author Jiho Park
 * @version 1.0.0
 */
public class FileHandler {
    private static final Logger log = LoggerFactory.getLogger(FileHandler.class);

    public FileHandler(String url) throws IOException {
        Dotenv dotenv = Dotenv.load();
        String token = dotenv.get("GITHUB_TOKEN");
        GitHubHandler ghHandler = (token == null)
                ? new GitHubHandler()
                : new GitHubHandler(token);

        if (url.contains("/blob/")) {
            // url to a Github file
            log.info("This is a url to a Github file");
            String fileContent = new String();
            try {
                fileContent = ghHandler.getFileContentFromUrl(url);
            } catch (Exception e) {
                log.error(e.getMessage());
            }
            makeFileSquares(url, fileContent);
        } else if (url.contains("/tree/") || isRepoRoot(url)) {
            // url to a Github directory / root directory
            log.info("This is a url to a Github directory");
            setRepositoryData(ghHandler, url);
        } else {
            log.error("Please enter a valid Github url");
        }
    }

    private boolean isRepoRoot(String url) {
        String[] urlParts = url.trim().split("/");
        return urlParts.length == 5;
    }

    private void setRepositoryData(GitHubHandler ghHandler, String url) {
        ArrayList<String> list = new ArrayList<>();
        try {
            list = (ArrayList<String>) ghHandler.listFiles(url);
        } catch (Exception e) {
            log.error(e.getMessage());
        }

        for (int i = 0; i < list.size(); i++) {
            String fileContent = new String();
            String fileUrl = url;
            if (isRepoRoot(url)) {
                fileUrl = url + "/blob/main/" + list.get(i);
            } else {
                fileUrl = url.replace("tree", "blob")
                        + list.get(i).substring(list.get(i).lastIndexOf("/"));
            }
            try {
                fileContent = ghHandler.getFileContentFromUrl(fileUrl);
            } catch (Exception e) {
                log.error(e.getMessage());
            }
            makeFileSquares(list.get(i), fileContent);
        }
    }

    private void makeFileSquares(String filePath, String fileContent) {
        int lineCount = 1;
        Square square = new Square(filePath);
        for (int i = 0; i < fileContent.length(); i++) {
            if (fileContent.charAt(i) == '\n') {
                lineCount++;
            }
        }
        square.setLines(lineCount);
        square.setContent(fileContent);
        Repository.getInstance().addFileSquare(square);
    }
}
