package com.application.ToDoList.config;

import com.application.ToDoList.model.Task;
import com.application.ToDoList.repository.taskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class DataSeeder implements CommandLineRunner {

    final private taskRepository repo;

    public DataSeeder(taskRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) throws Exception {
        repo.deleteAll();
        System.out.println("Previous Data Deleted");


        Task t1=new Task("Grocery Shopping");
        Task t2=new Task("Hostpital Visit");
        Task t3=new Task("Watering Plants");

        repo.saveAll(List.of(t1,t2,t3));

        System.out.println("Dummy data inserted");


    }
}
