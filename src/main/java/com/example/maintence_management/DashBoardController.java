package com.example.maintence_management;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.fxml.FXML;

import java.io.IOException;

public class DashBoardController {

    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;

    public void dashboard(ActionEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(getClass().getResource("DashboardM.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);

        stage.setScene(scene);
        stage.setResizable(true);

        stage.setScene(scene);
        stage.show();


        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        stage.setX((screenBounds.getWidth() - stage.getWidth()) / 2);
        stage.setY((screenBounds.getHeight() - stage.getHeight()) / 2);
    }

    public void Customers(ActionEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(getClass().getResource("Customer.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);

        stage.setScene(scene);
        stage.setResizable(true);

        stage.setScene(scene);
        stage.show();


        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        stage.setX((screenBounds.getWidth() - stage.getWidth()) / 2);
        stage.setY((screenBounds.getHeight() - stage.getHeight()) / 2);
    }

    public void Vehicles(ActionEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(getClass().getResource("Vehicle.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);

        stage.setScene(scene);
        stage.setResizable(true);

        stage.setScene(scene);
        stage.show();


        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        stage.setX((screenBounds.getWidth() - stage.getWidth()) / 2);
        stage.setY((screenBounds.getHeight() - stage.getHeight()) / 2);
    }

    public void Service(ActionEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(getClass().getResource("Service.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);

        stage.setScene(scene);
        stage.setResizable(true);

        stage.setScene(scene);
        stage.show();


        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        stage.setX((screenBounds.getWidth() - stage.getWidth()) / 2);
        stage.setY((screenBounds.getHeight() - stage.getHeight()) / 2);
    }

    public void Servicerecords(ActionEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(getClass().getResource("Servicerecords.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);

        stage.setScene(scene);
        stage.setResizable(true);

        stage.setScene(scene);
        stage.show();


        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        stage.setX((screenBounds.getWidth() - stage.getWidth()) / 2);
        stage.setY((screenBounds.getHeight() - stage.getHeight()) / 2);
    }

    public void payment(ActionEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(getClass().getResource("Payment.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);

        stage.setScene(scene);
        stage.setResizable(true);

        stage.setScene(scene);
        stage.show();


        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        stage.setX((screenBounds.getWidth() - stage.getWidth()) / 2);
        stage.setY((screenBounds.getHeight() - stage.getHeight()) / 2);
    }

    public void Reports(ActionEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(getClass().getResource("Reports.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);

        stage.setScene(scene);
        stage.setResizable(true);

        stage.setScene(scene);
        stage.show();


        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        stage.setX((screenBounds.getWidth() - stage.getWidth()) / 2);
        stage.setY((screenBounds.getHeight() - stage.getHeight()) / 2);
    }

    @FXML
    private void hoverOn(MouseEvent event) {
        Button btn = (Button) event.getSource();
        btn.setStyle("-fx-background-color:#00A63E; -fx-text-fill: white;");
    }

    @FXML
    private void hoverOff(MouseEvent event) {
        Button btn = (Button) event.getSource();
        btn.setStyle("-fx-background-color: #5CE65C; -fx-text-fill: black;");
    }


    public void handleExit(ActionEvent actionEvent) {
        System.exit(0);
    }





}
