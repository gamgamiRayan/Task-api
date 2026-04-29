package com.rayan.taskapi.controller;

import com.rayan.taskapi.model.Task;
import com.rayan.taskapi.service.TaskService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private TaskService service = new TaskService();

    @GetMapping
    public List<Task> getTasks() {
        return service.getAllTasks();
    }

    @PostMapping
    public String addTask(@RequestBody Task task){
        service.addTask(task);
        return "Task added: " + task;
    }

    @DeleteMapping("/{index}")
    public String deleteTask(@PathVariable int index){
        service.deleteTask(index);
        return "Task deleted at index " + index;
    }

}
