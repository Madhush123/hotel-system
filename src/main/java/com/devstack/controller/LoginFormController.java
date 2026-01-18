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


public class LoginFormController {
    public AnchorPane context;
    public TextField txtEmail;
    public PasswordField txtPassword;


    public void openMainForm(MouseEvent event) throws IOException {
        setUi("MainForm");
    }

    public void openRegisterForm(MouseEvent event) throws IOException {
        setUi("RegisterForm");
    }

    private void setUi(String ui) throws IOException {
        Stage stage = (Stage) context.getScene().getWindow();
        URL resource = getClass().getResource("/com/devstack/view/"+ui+".fxml");
        Parent root = FXMLLoader.load(resource);
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }

    public void loginOnAction(ActionEvent actionEvent) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_api","root","2000Jun23");
            String sql="SELECT * FROM user WHERE email=? AND password=?";
            PreparedStatement stm=connection.prepareStatement(sql);
            stm.setObject(1, txtEmail.getText().trim());
            stm.setObject(2, txtPassword.getText().trim());
            boolean isSaved=stm.execute();
            if(isSaved){
                new Alert(Alert.AlertType.INFORMATION,"saved...").show();
            }
        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
        }
    }



}
