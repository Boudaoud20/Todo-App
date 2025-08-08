package com.github.boudaoud20.todoapp.controllers;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.util.Objects;

public class TaskViewDialog {
    @FXML
    public MFXTextField textField;
    @FXML
    public TextArea textArea;
    @FXML
    public MFXButton modifyButton;
    @FXML
    public MFXComboBox<String> comboBox;
    @FXML
    public MFXButton delete;

    public void cancelButtonClicked(ActionEvent actionEvent) {
        ((Stage) (textField.getScene()).getWindow()).close();
    }

    @FXML
    public void initialize() {
        comboBox.getItems().addAll("In Progress", "Done");
        Image image = new Image(Objects.requireNonNull(getClass().
                getResourceAsStream("/com/github/boudaoud20/todoapp/icon.png")));
        textField.sceneProperty().addListener((observable, oldValue, newValue) -> {
            if (textField.getScene() != null) {
                Platform.runLater(() -> {
                    if ((Stage) textField.getScene().getWindow() != null)
                        ((Stage) textField.getScene().getWindow()).getIcons().add(image);
                });
            }
            Platform.runLater(() -> {
                if (comboBox.getValue().equals("Done")) {
                    //disable the fields
                    modifyButton.setVisible(false);
                    textField.setEditable(false);
                    textArea.setEditable(false);
                    comboBox.setEditable(false);
                    comboBox.setFloatingText("Status");
                    comboBox.getItems().clear();
                    comboBox.getItems().add("Done");
                    comboBox.setValue("Done");
                }
            });

        });
    }

}
