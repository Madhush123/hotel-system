package com.devstack.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

public class RegisterFormController {
    public TextField txtName;
    public PasswordField txtPassword;
    public TextField txtEmail;

    public AnchorPane context;

    public void openLoginForm(MouseEvent event) throws IOException {
        setUi("LoginForm");
    }

    public void backToMainFormOnAction(ActionEvent actionEvent) throws IOException {
        setUi("MainForm");
    }

    private void setUi(String ui) throws IOException {
        Stage stage = (Stage) context.getScene().getWindow();
        URL resource = getClass().getResource("/com/devstack/view/"+ui+".fxml");
        Parent root = FXMLLoader.load(resource);
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }

    public void registerOnAction(ActionEvent actionEvent) {
        try{
           Class.forName("com.mysql.cj.jdbc.Driver");
           Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_api","root","2000Jun23");
           String sql="INSERT INTO user VALUES(?,?,?,?)";
            PreparedStatement stm=connection.prepareStatement(sql);
            stm.setObject(1, UUID.randomUUID().toString());
            stm.setObject(2, txtName.getText().trim());
            stm.setObject(3, txtEmail.getText().trim());
            stm.setObject(4, txtPassword.getText().trim());
            int rows=stm.executeUpdate();
            if (rows > 0) {
                new Alert(Alert.AlertType.INFORMATION, "Saved successfully").show();
            }


        }catch (ClassNotFoundException |SQLException e){
            e.printStackTrace();
        }
    }


}
