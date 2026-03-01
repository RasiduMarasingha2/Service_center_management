package com.example.maintence_management;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;

import java.io.IOException;

public class Main extends Application {

    public static void main(String[] args) {
        try {
            launch(args);
        } catch (Exception e) {
            System.err.println("Error launching application: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void start(Stage stage) throws IOException {
        try {
            stage.initStyle(StageStyle.UNDECORATED);

            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Login.fxml"));
            if (fxmlLoader.getLocation() == null) {
                throw new RuntimeException("Cannot load Login.fxml. Check if file exists in resources.");
            }

            Scene scene = new Scene(fxmlLoader.load(), 779, 478);

            stage.setScene(scene);
            stage.setResizable(true);

            stage.show();

            Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

            stage.setX((screenBounds.getWidth() - stage.getWidth()) / 2);
            stage.setY((screenBounds.getHeight() - stage.getHeight()) / 2);
        } catch (Exception e) {
            System.err.println("Error starting application: " + e.getMessage());
            e.printStackTrace();
            stage.close();
        }
    }
}
