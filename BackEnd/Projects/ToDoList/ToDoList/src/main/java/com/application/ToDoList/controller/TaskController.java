package com.application.ToDoList.controller;


import com.application.ToDoList.model.Task;
import com.application.ToDoList.service.taskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/task")
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
public class TaskController {
    private final  taskService service;

    public TaskController(taskService service) {
        this.service = service;
    }

    @GetMapping
    public List<Task> getTasks(){
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
           service.delete(id);
    }

}
