package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class Solution01Controller {

    @FXML
    private TextField resField;

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

    @FXML
    void onClickShowButton(ActionEvent event) {
        this.startSolution();
    }

    void startSolution() {

    }

}
