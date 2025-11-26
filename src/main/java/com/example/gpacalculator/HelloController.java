package com.example.gpacalculator;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.shape.Arc;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.util.Pair;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class HelloController implements Initializable {
    @FXML
    private Label welcomeLabel;
    @FXML
    private Label usernameLabel;
    @FXML
    private Button historyBtn;
    @FXML
    private Button logoutBtn;
    @FXML
    private Arc deco1;
    @FXML
    private Arc deco2;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (DataStore.currentUser != null && usernameLabel != null) {
            usernameLabel.setText("User: " + DataStore.currentUser.getUsername());
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) throws IOException {
        DataStore.currentUser = null;
        DataStore.students.clear();
        DataStore.summation = 0.0;
        DataStore.total = 0.0;

        Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(
                HelloApplication.class.getResource("style.css").toExternalForm()
        );
        stage.setScene(scene);
        stage.setTitle("GPA Calculator - Login");
        stage.show();
    }

    @FXML
    private void viewHistory(ActionEvent event) throws IOException {
        if (DataStore.currentUser == null) {
            return;
        }

        Parent root = FXMLLoader.load(getClass().getResource("history.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(
                HelloApplication.class.getResource("style.css").toExternalForm()
        );
        stage.setScene(scene);
        stage.setTitle("My History");
        stage.show();
    }

    @FXML
    private Button ansBtn;
    @FXML
    private TextField Tcredit;
    @FXML
    private TextField cName;
    @FXML
    private TextField cCode;
    @FXML
    private TextField cCredit;
    @FXML
    private TextField T1Name;
    @FXML
    private TextField T2Name;
    @FXML
    private TextField Grade;
    @FXML
    private Button SubmitBtn;
    @FXML
    private Button AddBtn;
    @FXML
    private Label warning;
    @FXML
    private ListView<String> lst;
    @FXML
    private HBox delin;
    @FXML
    private void switchToNextScene(ActionEvent event) throws IOException {
        DataStore.students.clear();
        DataStore.summation=0.0;
        DataStore.total=0.0;
        Parent root = FXMLLoader.load(getClass().getResource("mainPage.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Main Page");
        scene.getStylesheets().add(
                HelloApplication.class.getResource("style.css").toExternalForm()
        );
        stage.show();
    }
    @FXML
    private void returnHome(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("hello-view.fxml"));

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setTitle("GPA Calculator");
        scene.getStylesheets().add(
                HelloApplication.class.getResource("style.css").toExternalForm()
        );
        stage.show();
    }

    @FXML
    private void saveData() {

        if (Tcredit.getText().isEmpty() ||
                cName.getText().isEmpty() ||
                cCode.getText().isEmpty() ||
                cCredit.getText().isEmpty() ||
                Grade.getText().isEmpty()) {
            warning.setText("Please fill all the fields!");
            return;
        } else {
            warning.setText("Submitted Successfully!");
        }
        double t = Double.parseDouble(Tcredit.getText());
        DataStore.total = t;
        String name = cName.getText();
        String code = cCode.getText();
        double credit = Double.parseDouble(cCredit.getText());
        String t1Name = T1Name.getText();
        String t2Name = T2Name.getText();
        String grade = Grade.getText().trim();

        double point;
        switch (grade.toUpperCase()) {
            case "A+":
                point = 4.0;
                break;
            case "A":
                point = 3.75;
                break;
            case "A-":
                point = 3.50;
                break;
            case "B+":
                point = 3.25;
                break;
            case "B":
                point = 3.00;
                break;
            case "B-":
                point = 2.75;
                break;
            case "C+":
                point = 2.50;
                break;
            case "C":
                point = 2.25;
                break;
            case "D":
                point = 2.00;
                break;
            default:
                point = 0.0;
        }
        if (point == 0.0) {
            grade = "F";
        }
        Pair<String, Double> p = new Pair<>(grade.toUpperCase(), point);
        StudentData student = new StudentData(name, code, credit, t1Name, t2Name, p);
        DataStore.students.add(student);
        DataStore.summation += credit;

        if (Math.abs(DataStore.summation - DataStore.total) < 0.0001) {
            SubmitBtn.setDisable(false);
            AddBtn.setDisable(true);
        }
        lst.getItems().add(code);
        cName.clear();
        cCode.clear();
        cCredit.clear();
        T1Name.clear();
        T2Name.clear();
        Grade.clear();
    }

    @FXML
    private void handleSubmit(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("Award.fxml"));

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setTitle("Award Sheet!");
        scene.getStylesheets().add(
                HelloApplication.class.getResource("style.css").toExternalForm()
        );
        stage.show();
    }

    @FXML
    private Label txt;
    @FXML
    private ListView<String> cname;
    @FXML
    private ListView<String> ccode;
    @FXML
    private ListView<String> ccredit;
    @FXML
    private ListView<String> t1name;
    @FXML
    private ListView<String> t2name;
    @FXML
    private ListView<String> grade;
    @FXML
    private Button clrrtn;
    @FXML
    private Label cn;
    @FXML
    private Label cc;
    @FXML
    private Label ccd;
    @FXML
    private Label t1;
    @FXML
    private Label t2;
    @FXML
    private Label g;

    @FXML
    private void showAns() {
        deco1.setVisible(false);
        deco2.setVisible(false);
        ansBtn.setVisible(false);
        txt.setText("Your Result!");
        cname.getItems().clear();
        cname.setVisible(true);
        ccode.getItems().clear();
        ccode.setVisible(true);
        ccredit.getItems().clear();
        ccredit.setVisible(true);
        t1name.getItems().clear();
        t2name.getItems().clear();
        t1name.setVisible(true);
        t2name.setVisible(true);
        grade.getItems().clear();
        grade.setVisible(true);
        clrrtn.setVisible(true);
        cn.setVisible(true);
        cc.setVisible(true);
        g.setVisible(true);
        ccd.setVisible(true);
        t1.setVisible(true);
        t2.setVisible(true);
        double gpa = 0.0;
        StringBuilder coursesData = new StringBuilder();

        for (StudentData it : DataStore.students) {
            gpa = gpa + (it.getcCredit() * it.getGrade().getValue());
            cname.getItems().add(it.getcName());
            ccode.getItems().add(it.getcCode());
            t1name.getItems().add(it.getT1Name());
            t2name.getItems().add(it.getT2Name());
            ccredit.getItems().add(String.valueOf(it.getcCredit()));
            grade.getItems().add(String.valueOf(it.getGrade().getKey()));

            // Build course data string for database
            coursesData.append(it.getcCode()).append(":").append(it.getcName())
                    .append(":").append(it.getcCredit()).append(":").append(it.getGrade().getKey())
                    .append(";");
        }
        gpa = gpa / DataStore.summation;
        ccredit.getItems().add("Total = " + String.valueOf(DataStore.summation));
        grade.getItems().add("GPA = " + String.valueOf(gpa));

        // Save to database if user is logged in
        if (DataStore.currentUser != null) {
            DatabaseManager.saveHistory(
                    DataStore.currentUser.getId(),
                    DataStore.summation,
                    gpa,
                    coursesData.toString()
            );
        }
    }
    @FXML
    private HBox delcontrol;
    @FXML
    private GridPane formgrid;
    @FXML
    private VBox lstView;
    @FXML
    private HBox buttons;
    @FXML
    private TextField delcourse;
    @FXML
    private Label delwarning;
    @FXML
    private void del(){
        if(DataStore.summation == 0.0) {
            warning.setText("No Course to Delete!");
        }
        else {
            warning.setText("");
            delin.setVisible(true);
            delcontrol.setVisible(true);
            formgrid.setVisible(false);
            lstView.setVisible(false);
            buttons.setVisible(false);
        }
    }
    @FXML
    private void cntdel(){
        String str=delcourse.getText();
        for(StudentData it : DataStore.students){
            if(it.getcCode().equals(str)){
                DataStore.summation -= it.getcCredit();
                DataStore.students.remove(it);
                delwarning.setText("Course "+str+" has been deleted!");
                if (Math.abs(DataStore.summation - DataStore.total) > 0.0001) {
                    SubmitBtn.setDisable(true);
                    AddBtn.setDisable(false);
                }
                return;
            }
        }
        delwarning.setText(str+" - No Such Course Found!");
    }
    @FXML
    private void cntlcancel(){
        delwarning.setText("");
        delin.setVisible(false);
        delcontrol.setVisible(false);
        formgrid.setVisible(true);
        lstView.setVisible(true);
        buttons.setVisible(true);
        lst.getItems().clear();
        for(StudentData it : DataStore.students){
            lst.getItems().add(it.getcCode());
        }
    }
}


