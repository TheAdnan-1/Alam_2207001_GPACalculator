package com.example.gpacalculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Button loginBtn;
    @FXML
    private Button registerBtn;
    @FXML
    private Label messageLabel;

    @FXML
    private void handleLogin(ActionEvent event) throws IOException {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter username and password!");
            return;
        }

        User user = DatabaseManager.loginUser(username, password);
        if (user != null) {
            DataStore.currentUser = user;
            messageLabel.setText("Login successful!");

            // Navigate to main application
            Parent root = FXMLLoader.load(getClass().getResource("hello-view.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(
                    HelloApplication.class.getResource("style.css").toExternalForm()
            );
            stage.setScene(scene);
            stage.setTitle("GPA Calculator");
            stage.show();
        } else {
            messageLabel.setText("Invalid username or password!");
        }
    }

    @FXML
    private void handleRegister(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter username and password!");
            return;
        }

        if (username.length() < 3) {
            messageLabel.setText("Username must be at least 3 characters!");
            return;
        }

        if (password.length() < 4) {
            messageLabel.setText("Password must be at least 4 characters!");
            return;
        }

        boolean success = DatabaseManager.registerUser(username, password);
        if (success) {
            messageLabel.setText("Registration successful! Please login.");
            usernameField.clear();
            passwordField.clear();
        } else {
            messageLabel.setText("Username already exists!");
        }
    }
}
