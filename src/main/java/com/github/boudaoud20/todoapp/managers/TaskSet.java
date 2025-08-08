package com.github.boudaoud20.todoapp.managers;

import com.github.boudaoud20.todoapp.controllers.Todo;
import com.github.boudaoud20.todoapp.dtos.TaskDTO;

import java.io.*;
import java.util.*;
import java.util.function.Predicate;

public class TaskSet implements java.io.Serializable, Comparator<TaskDTO> {
    private Set<TaskDTO> taskSet;
    private static final String FILE_NAME = "src/main/resources/com/github/boudaoud20/todoapp/tasks.ser";


    @Serial
    private static final long serialVersionUID = 1L;

    public TaskSet() {
        this.taskSet = new TreeSet<>(this);
    }

    public Set<TaskDTO> getTaskSet() {
        return taskSet;
    }

    public void addTask(TaskDTO task) {
        taskSet.add(task);
    }

    public TaskDTO getTaskById(int id) {
        for (TaskDTO taskDTO : taskSet) {
            if (taskDTO.getId() == id)
                return taskDTO;
        }
        return null;
    }

    public void removeById(int id) {
        for (TaskDTO taskDTO : taskSet) {
            if (taskDTO.getId() == id) {
                taskSet.remove(taskDTO);
                return;
            }
        }
    }

    public void writeObject() {
        //write the set
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(getTaskSet());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int readObject() throws IOException, ClassNotFoundException {

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            //set the taskSet to empty if the file doesn't exist'
            file.createNewFile();
            throw new FileNotFoundException("File not found");
        } else {
            //read the file and return the number of tasks in the file
            ObjectInputStream out = new ObjectInputStream(new FileInputStream(FILE_NAME));
            try {
                taskSet = (Set<TaskDTO>) (out.readObject());
                return taskSet.size();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }
    }

    public void removeTask(TaskDTO taskDTO) {
        taskSet.remove(taskDTO);
    }

    @Override
    public int compare(TaskDTO o1, TaskDTO o2) {
        //apply sorting
        if (o1.getTaskStatus().equals("In Progress") && o2.getTaskStatus().equals("Done"))
            return -1;
        else if (o1.getTaskStatus().equals("Done") && o2.getTaskStatus().equals("In Progress"))
            return 1;
        else
            return o1.getId() - o2.getId();
    }

}
