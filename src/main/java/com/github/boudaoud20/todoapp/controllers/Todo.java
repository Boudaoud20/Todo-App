package com.github.boudaoud20.todoapp.controllers;

import com.github.boudaoud20.todoapp.dtos.TaskDTO;
import com.github.boudaoud20.todoapp.managers.TaskSet;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Todo {
    @FXML
    public MFXComboBox<String> comboBox;
    @FXML
    public VBox vBox;
    private TaskSet taskSet;
    private Set<TaskDTO> taskAlert;
    private int id;
    private Stage currentStage;

    @FXML
    public void addTaskButtonClicked(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/github/boudaoud20/todoapp/task_add_dialog.fxml"));
            Parent root = loader.load();
            //upload TaskAddDialog Controller
            TaskAddDialog controller = loader.getController();
            controller.setInstance(this);
            Scene scene = new Scene(root);
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/com/github/boudaoud20/todoapp/styles/dialog-style.css")).toExternalForm());
            Stage stage = new Stage();
            stage.setMinWidth(450);
            stage.setMinHeight(400);
            stage.setTitle("Add Task");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //adding a new task to the taskSet and updating the serialized file, alert
    public void addNewTask(TaskDTO taskDTO) {
        taskSet.addTask(taskDTO);
        addAlert(taskDTO);
        taskSet.writeObject();
        id++;
    }

    public void displayAll() {
        //deleting task cards
        vBox.getChildren().clear();
        try {
            //display task cards
            for (TaskDTO taskDTO : taskSet.getTaskSet()) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/github/boudaoud20/todoapp/task-card.fxml"));
                HBox taskCard = loader.load();
                TaskCard controller = loader.getController();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(" HH:mm: a, dd/MM/yyyy ");
                controller.setTaskDetails(taskDTO.getTaskName(), taskDTO.getTaskTimeStamp().format(formatter), taskDTO.getTaskStatus(), this, taskDTO.getId());
                vBox.getChildren().add(taskCard);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }


    public int getId() {
        return id;
    }

    public TaskSet getTaskList() {
        return taskSet;
    }


    private void filtering(String status) {
        vBox.getChildren().clear();
        if (!status.equals("All")) {
            TaskSet tempSet = new TaskSet();
            for (TaskDTO taskDTO : taskSet.getTaskSet()) {
                if (taskDTO.getTaskStatus().equals(status))
                    tempSet.addTask(taskDTO);
            }
            try {
                for (TaskDTO taskDTO : tempSet.getTaskSet()) {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/github/boudaoud20/todoapp/task-card.fxml"));
                    HBox taskCard = loader.load();
                    TaskCard controller = loader.getController();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(" HH:mm: a, dd/MM/yyyy ");
                    controller.setTaskDetails(taskDTO.getTaskName(), taskDTO.getTaskTimeStamp().format(formatter), taskDTO.getTaskStatus(), this, taskDTO.getId());
                    vBox.getChildren().add(taskCard);
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            displayAll();
        }
    }

    private void initializeAlert() {
        taskAlert = new LinkedHashSet<>();
        for (TaskDTO taskDTO : taskSet.getTaskSet()) {
            if (taskDTO.getTaskStatus().equals("In Progress"))
                taskAlert.add(taskDTO);
        }
    }

    private void initializeComboBox() {
        comboBox.getItems().addAll("All", "Done", "In Progress");
        comboBox.setValue("All");
        comboBox.setOnAction(event -> filtering(comboBox.getValue()));
    }

    private void initializeTaskSet() {
        taskSet = new TaskSet();
        try {
            //return the number of tasks of they exist in the serialized file as id.
            id = taskSet.readObject();
            displayAll();
        } catch (IOException | ClassNotFoundException e) {
            id = 0;
        }
    }

    private TaskDTO retrieveFirstElement() {
        Iterator<TaskDTO> iterator = taskAlert.iterator();
        if (iterator.hasNext())
            return iterator.next();
        else
            return null;
    }

    private void moveToBottom(TaskDTO taskDTO) {
        taskAlert.remove(taskDTO);
        taskAlert.add(taskDTO);
    }

    @FXML
    public void initialize() {
        initializeTaskSet();
        initializeAlert();
        initializeComboBox();
        Platform.runLater(() -> {
            currentStage = (Stage) comboBox.getScene().getWindow();
            if (!taskAlert.isEmpty()) {
                Timeline timeLine = new Timeline(new KeyFrame(javafx.util.Duration.millis(45000), event -> {
                    Platform.runLater(() -> {
                        if (!taskAlert.isEmpty()) {
                            TaskDTO task = retrieveFirstElement();
                            moveToBottom(task);
                            ButtonType remindMeLater = new ButtonType("Remind Me Later", ButtonBar.ButtonData.OTHER);
                            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                            alert.setTitle("Task Reminder");
                            alert.setHeaderText("Task Reminder");
                            alert.getButtonTypes().setAll(ButtonType.OK, remindMeLater);
                            alert.setContentText(task.getTaskName() + "\n" + task.getDescription());
                            alert.initOwner(currentStage);
                            Optional<ButtonType> action = alert.showAndWait();
                            if (action.isPresent()) {
                                if (!(action.get() == remindMeLater))
                                    taskAlert.remove(task);
                            }
                        }
                    });
                }));
                timeLine.setCycleCount(Timeline.INDEFINITE);
                timeLine.play();
            }
        });
    }

    public void removeAlert(TaskDTO taskDTO) {
        taskAlert.remove(taskDTO);
    }

    private void addAlert(TaskDTO taskDTO) {
        taskAlert.add(taskDTO);
    }


}
