package com.github.boudaoud20.todoapp.controllers;

import com.github.boudaoud20.todoapp.dtos.TaskDTO;
import com.github.boudaoud20.todoapp.exceptions.IncompletedDataException;
import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.time.LocalDateTime;
import java.util.Objects;

public class TaskAddDialog {
    @FXML
    public MFXTextField textField;
    @FXML
    public TextArea textArea;

    private Todo todoController;

    @FXML
    public void cancelButtonClicked(ActionEvent actionEvent) {
        closeDialog();
    }

    @FXML
    public void submitButtonClicked(ActionEvent actionEvent) {
        try {
            TaskDTO taskDTO = new TaskDTO(textField.getText(), LocalDateTime.now(), "In Progress", textArea.getText(), todoController.getId());
            todoController.addNewTask(taskDTO);
            todoController.displayAll();
            closeDialog();
        } catch (IncompletedDataException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText(e.getMessage());
            textArea.setText("");
            textField.setText("");
            alert.showAndWait();
        }
    }

    private void closeDialog() {
        ((Stage) (textField.getScene().getWindow())).close();
    }

    public void setInstance(Todo todoController) {
        this.todoController = todoController;
    }

    @FXML
    public void initialize() {
        textField.sceneProperty().addListener((observable, oldValue, newValue) -> {
            if (textField.getScene() != null) {
                Platform.runLater(() -> {
                    Stage stage = (Stage) textField.getScene().getWindow();
                    if (stage != null) {
                        stage.getIcons().add(new Image(Objects.requireNonNull(
                                getClass().getResourceAsStream("/com/github/boudaoud20/todoapp/icon.png")
                        )));
                    }
                });
            }
        });
    }

}
