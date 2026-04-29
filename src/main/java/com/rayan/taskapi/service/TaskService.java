package com.rayan.taskapi.service;

import com.rayan.taskapi.model.Task;
import java.util.ArrayList;
import java.util.List;

public class TaskService {

    private List<Task> tasks = new ArrayList<>();

    public List<Task> getAllTasks(){
        return tasks;
    }

    public void addTask(Task task){
        tasks.add(task);
    }

    public void deleteTask(int index){
        if(index >= 0 && index < tasks.size()){
            tasks.remove(index);
        }
    }
}
