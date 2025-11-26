package com.example.gpacalculator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.shape.Arc;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.util.Pair;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AwardController {

    @FXML private Arc deco1;
    @FXML private Arc deco2;
    @FXML private Button ansBtn;
    @FXML private Label txt;
    @FXML private ListView<String> cname;
    @FXML private ListView<String> ccode;
    @FXML private ListView<String> ccredit;
    @FXML private ListView<String> t1name;
    @FXML private ListView<String> t2name;
    @FXML private ListView<String> grade;
    @FXML private Button clrrtn;

    @FXML
    public void initialize() {
        // load all rows from DB
        cname.getItems().clear();
        ccode.getItems().clear();
        ccredit.getItems().clear();
        t1name.getItems().clear();
        t2name.getItems().clear();
        grade.getItems().clear();

        String sql = "SELECT * FROM courses ORDER BY id";
        double totalCredit = 0.0;
        double weighted = 0.0;
        try (PreparedStatement ps = Database.getConn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String name = rs.getString("cName");
                String code = rs.getString("cCode");
                double credit = rs.getDouble("credit");
                String t1 = rs.getString("t1Name");
                String t2 = rs.getString("t2Name");
                String g = rs.getString("grade");
                double point = rs.getDouble("point");

                cname.getItems().add(name);
                ccode.getItems().add(code);
                ccredit.getItems().add(String.valueOf(credit));
                t1name.getItems().add(t1);
                t2name.getItems().add(t2);
                grade.getItems().add(g);

                totalCredit += credit;
                weighted += credit * point;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if (totalCredit > 0) {
            double gpa = weighted / totalCredit;
            ccredit.getItems().add("Total = " + totalCredit);
            grade.getItems().add("GPA = " + String.format("%.3f", gpa));
        } else {
            ccredit.getItems().add("Total = 0");
            grade.getItems().add("GPA = 0.000");
        }
    }

    @FXML
    private void showAns() {
        // kept for compatibility if Award.fxml has a show button
    }

    @FXML
    private void clearAndReturn(ActionEvent event) throws IOException {
        // return to home
        Parent root = FXMLLoader.load(getClass().getResource("hello-view.fxml"));
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(HelloApplication.class.getResource("style.css").toExternalForm());
        stage.setScene(scene);
    }
}
