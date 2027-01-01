package com.application.ToDoList.service;


import com.application.ToDoList.model.Task;
import com.application.ToDoList.repository.taskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class taskService {

     final private taskRepository repo;

    public taskService(taskRepository repo) {
        this.repo = repo;
    }

    public  List<Task> getAll(){
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
