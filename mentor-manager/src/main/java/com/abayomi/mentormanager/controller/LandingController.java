package com.abayomi.mentormanager.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class LandingController {

    @FXML
    private void mentorLogin() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Prototype: Mentor login (stub)", ButtonType.OK);
        alert.showAndWait();
    }

    @FXML
    private void studentLogin() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Prototype: Student login (stub)", ButtonType.OK);
        alert.showAndWait();
    }

    @FXML
    private void adminLogin() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Prototype: Admin login (stub)", ButtonType.OK);
        alert.showAndWait();
    }
}
