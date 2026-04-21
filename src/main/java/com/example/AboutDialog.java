package com.example;

import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.ButtonBar.ButtonData;

public class AboutDialog extends Dialog<String> {
    public AboutDialog() {
        this.setTitle("Névjegy");
        ButtonType type = new ButtonType("Ok", ButtonData.OK_DONE);
        this.getDialogPane().getButtonTypes().add(type);
        this.setContentText("Erős István");
    }
}
