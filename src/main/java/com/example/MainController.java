package com.example;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainController {

    void showAboutDialog() {
        try {
            tryShowAboutDialog();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
    void tryShowAboutDialog() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("aboutScene.fxml"));
        Scene scene = new Scene(loader.load());
        Stage stage = new Stage();
        stage.initOwner(App._stage);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(scene);
        stage.show();        
    }

    @FXML
    void onClickAboutButton(ActionEvent event) {
        showAboutDialog();
    }



    @FXML
    void onClickSolution01(ActionEvent event) {
        System.out.println("Első");
        App.setRoot("solution01Scene");
    }

    @FXML
    void onClickSolution02(ActionEvent event) {

    }

    @FXML
    void onClickSolution03(ActionEvent event) {

    }

    @FXML
    void onClickSolution04(ActionEvent event) {

    }

    @FXML
    void onClickSolution05(ActionEvent event) {

    }

    @FXML
    void onClickSolution06(ActionEvent event) {

    }

    @FXML
    void onClickSolution07(ActionEvent event) {

    }

    @FXML
    void onClickSolution08(ActionEvent event) {

    }

    @FXML
    void onClickSolution09(ActionEvent event) {

    }

    @FXML
    void onClickSolution10(ActionEvent event) {

    }

}
