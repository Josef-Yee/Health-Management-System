/**
 * HelloController.java
 * Controller class for the Hospital Management System GUI.
 *
 * This class handles user interaction with the GUI defined in hello-view.fxml.
 * It includes logic for managing patients, staff, appointments, doctors, billing, and inventory.
 *
 * Authors: Josef Yee, Anneth Maziku, Revathi Mudimela
 * Course: CPSC 233 Final Project
 */



package ca.ucalgary.finalprojectgui;

import Data.Data;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Parent;

import java.io.File;
import java.io.IOException;

public class HelloApplication extends Application {

    private static String initialFilePath = null;

    public static void main(String[] args) {
        if (args.length > 0) {
            initialFilePath = args[0];  // Take the first command line argument as a file path
        }
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Parent root = fxmlLoader.load();

        // Load the controller to interact with it
        HelloController controller = fxmlLoader.getController();

        // Try loading the file if one was provided
        if (initialFilePath != null) {
            File file = new File(initialFilePath);
            if (file.exists()) {
                Data.loadEverythingFromCSV(file); // Load data into system
                controller.setCurrentSaveFile(file);
                controller.setStatus("Loaded file: " + file.getName(), true);
            } else {
                controller.setStatus("File not found: " + initialFilePath, false);
            }
        }

        Scene scene = new Scene(root, 1000, 700);
        stage.setTitle("Hospital Management System");
        stage.setScene(scene);
        stage.show();
    }
}
