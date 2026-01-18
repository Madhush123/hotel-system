package com.devstack.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class MainFormController {
    public AnchorPane context;

    public void openRegisterForm(MouseEvent mouseEvent) throws IOException {
        setUi("RegisterForm");
    }

    public void openLoginForm(MouseEvent mouseEvent) throws IOException {
        setUi("LoginForm");
    }

    private void setUi(String ui) throws IOException {
        Stage stage = (Stage) context.getScene().getWindow();
        URL resource = getClass().getResource("/com/devstack/view/"+ui+".fxml");
        Parent root = FXMLLoader.load(resource);
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
}
