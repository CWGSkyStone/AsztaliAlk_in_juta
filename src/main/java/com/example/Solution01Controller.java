package com.example;

import java.util.ArrayList;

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
        System.out.println("----------------");
        ArrayList<Employee> empList = Storage.readContent();
        // System.out.println("Darab: " + empList.size());

        double sum = 0;
        for(Employee emp : empList) {
            sum += emp.getSalary();
        }
        this.resField.setText(String.valueOf(sum));
    }

}
