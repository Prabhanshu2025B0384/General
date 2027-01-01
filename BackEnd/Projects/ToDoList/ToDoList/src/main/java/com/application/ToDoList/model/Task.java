package com.application.ToDoList.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Task {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String text;

    public Task(String groceryShopping) {
    }

    public Task() {

    }
}
