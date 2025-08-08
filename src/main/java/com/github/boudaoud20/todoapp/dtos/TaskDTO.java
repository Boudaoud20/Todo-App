package com.github.boudaoud20.todoapp.dtos;

import com.github.boudaoud20.todoapp.exceptions.IncompletedDataException;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;


public class TaskDTO implements Serializable {
    private String taskName;
    private LocalDateTime taskTimeStamp;
    private String taskStatus;
    private String description;
    private int id;

    @Serial
    private static final long serialVersionUID = 1L;

    public TaskDTO(String taskName, LocalDateTime taskTimeStamp, String taskStatus, String description, int id) throws IncompletedDataException {
        //set the task details if they are not empty or throw an exception if they are empty
        String message = "";
        boolean entered = false;
        if (taskName.trim().isEmpty()) {
            entered = true;
            message = "Task Name is required";
        }
        if (taskTimeStamp == null) {
            if (!entered)
                message = "Task TimeStamp is required";
            else
                message += ", task TimeStamp is required";
            entered = true;
        }
        if (taskStatus.trim().isEmpty()) {
            if (!entered)
                message = "Task Status is required";
            else
                message += ", task Status is required";
            entered = true;

        }
        if (description.trim().isEmpty()) {
            if (!entered)
                message = "Task Description is required";
            else
                message += ", task Description is required";
            entered = true;
        }
        if (entered)
            throw new IncompletedDataException(message);
        else {
            this.taskName = taskName;
            this.taskTimeStamp = taskTimeStamp;
            this.taskStatus = taskStatus;
            this.description = description;
            this.id = id;
        }
    }

    public String getTaskName() {
        return taskName;
    }


    public LocalDateTime getTaskTimeStamp() {
        return taskTimeStamp;
    }


    public String getTaskStatus() {
        return taskStatus;
    }

    public String getDescription() {
        return description;
    }

    public int getId() {
        return id;
    }

    public void setTaskDetails(String taskName, LocalDateTime taskTimeStamp, String taskStatus, String description) {
        //set the task details if they are not empty
        this.taskName = taskName;
        this.taskTimeStamp = taskTimeStamp;
        this.taskStatus = taskStatus;
        this.description = description;

    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        return this.id == ((TaskDTO) obj).id;
    }

}
