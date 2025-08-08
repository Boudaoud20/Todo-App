package com.github.boudaoud20.todoapp.controllers;

import com.github.boudaoud20.todoapp.dtos.TaskDTO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class TaskCard {
    @FXML
    public Label taskName;
    @FXML
    public Label taskTimeStamp;
    @FXML
    public Label taskStatus;

    private Todo todoController;
    private int id;

    @FXML
    public void handleViewTask(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().
                    getResource("/com/github/boudaoud20/todoapp/task_view_dialog.fxml"));
            Parent root = loader.load();
            //upload TaskViewDialog Controller
            TaskViewDialog controller = loader.getController();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(Objects.requireNonNull(getClass().
                    getResource("/com/github/boudaoud20/todoapp/styles/task-view-dialog.css")).toExternalForm());
            Stage stage = new Stage();
            stage.setMinWidth(450);
            stage.setMinHeight(400);
            stage.setTitle("View Task");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            //set the values to the controller
            TaskDTO task = todoController.getTaskList().getTaskById(id);
            controller.textField.setText(taskName.getText());
            controller.textArea.setText(task.getDescription());
            controller.comboBox.setValue(task.getTaskStatus());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(" HH:mm: a, dd/MM/yyyy ");

            controller.modifyButton.setOnMouseClicked(event -> {
                if (task.getTaskStatus().equals("In Progress")) {
                    //check if the fields are filled with the user
                    if (!controller.textField.getText().trim().isEmpty() && !controller.textArea.getText().trim().isEmpty()) {
                        //removing the old task to avoid the duplication
                        todoController.getTaskList().removeTask(task);
                        //set the values of the card
                        setTaskDetails(controller.textField.getText(), LocalDateTime.now().format(formatter), controller.comboBox.getValue(), todoController, id);
                        //adding the task values to the task list
                        task.setTaskDetails(controller.textField.getText(), LocalDateTime.now(), controller.comboBox.getValue(), controller.textArea.getText());
                        todoController.getTaskList().addTask(task);

                        if (taskStatus.getText().equals("Done"))
                            todoController.removeAlert(task);

                        //displaying
                        todoController.getTaskList().writeObject();
                        todoController.displayAll();
                        stage.close();
                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setContentText("Task Name and Description are required");
                        alert.showAndWait();
                    }
                }
            });


            controller.delete.setOnMouseClicked(event -> {
                todoController.getTaskList().removeById(id);
                if (task.getTaskStatus().equals("In Progress"))
                    todoController.removeAlert(task);
                todoController.getTaskList().writeObject();
                todoController.displayAll();
                stage.close();
            });
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }


    }

    public void setTaskDetails(String taskName, String taskTimeStamp, String taskStatus, Todo todoController, int id) {
        this.taskName.setText(taskName);
        this.taskTimeStamp.setText(taskTimeStamp);
        this.taskStatus.setText(taskStatus);
        this.todoController = todoController;
        this.id = id;
        applyStatusColor(taskStatus);
    }

    private void applyStatusColor(String status) {
        switch (status) {
            case "In Progress":
                taskStatus.setStyle("-fx-text-fill: orange;");
                break;
            case "Done":
                taskStatus.setStyle("-fx-text-fill: green;");
                break;
        }
    }

}
