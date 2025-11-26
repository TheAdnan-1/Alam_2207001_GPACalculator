package com.example.gpacalculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Initialize database
        DatabaseManager.initialize();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        scene.getStylesheets().add(
                HelloApplication.class.getResource("style.css").toExternalForm()
        );
        stage.setTitle("GPA Calculator - Login");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        // Close database connection when app closes
        DatabaseManager.close();
    }
}
