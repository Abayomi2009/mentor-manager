package com.abayomi.mentormanager.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MentorDashboardController {

    @FXML
    private Label mentorNameLabel;

    @FXML
    public void initialize() {
        mentorNameLabel.setText("Welcome, Mentor John");
}
}