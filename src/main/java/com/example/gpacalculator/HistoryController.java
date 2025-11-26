package com.example.gpacalculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;

public class HistoryController implements Initializable {
    @FXML
    private Label usernameLabel;
    @FXML
    private Label messageLabel;
    @FXML
    private ListView<String> historyListView;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (DataStore.currentUser != null) {
            usernameLabel.setText("User: " + DataStore.currentUser.getUsername());
            loadHistory();
        }
    }

    private void loadHistory() {
        List<HistoryRecord> history = DatabaseManager.getUserHistory(DataStore.currentUser.getId());

        if (history.isEmpty()) {
            messageLabel.setText("No history found. Calculate your GPA first!");
            return;
        }

        historyListView.getItems().clear();
        DateTimeFormatter inputFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        for (HistoryRecord record : history) {
            try {
                LocalDateTime dateTime = LocalDateTime.parse(record.getCalculationDate(), inputFormatter);
                String formattedDate = dateTime.format(outputFormatter);

                String displayText = String.format("%s | GPA: %.2f | Credits: %.1f",
                        formattedDate,
                        record.getGpa(),
                        record.getTotalCredits()
                );

                historyListView.getItems().add(displayText);

                // Add course details as sub-items
                String[] courses = record.getCoursesData().split(";");
                for (String course : courses) {
                    if (!course.trim().isEmpty()) {
                        String[] parts = course.split(":");
                        if (parts.length >= 4) {
                            String courseDetails = String.format("   └─ %s (%s) - %s credits - Grade: %s",
                                    parts[1], parts[0], parts[2], parts[3]);
                            historyListView.getItems().add(courseDetails);
                        }
                    }
                }
                historyListView.getItems().add(""); // Empty line for spacing
            } catch (Exception e) {
                System.err.println("Error parsing history record: " + e.getMessage());
            }
        }
    }

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("hello-view.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(
                HelloApplication.class.getResource("style.css").toExternalForm()
        );
        stage.setScene(scene);
        stage.setTitle("GPA Calculator");
        stage.show();
    }
}
