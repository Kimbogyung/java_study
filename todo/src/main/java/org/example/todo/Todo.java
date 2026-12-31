package org.example.todo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String todo;
    private Boolean completed;

    public Long getId() {
        return id;
    }

    public void update(String todo, boolean completed) {
        this.todo = todo;
        this.completed = completed;
    }

    public String getTodo() {
        return todo;
    }

    public Boolean getCompleted() {
        return completed;
    }

    protected Todo() {
    }

    public Todo (String todo, boolean completed) {
        this.todo = todo;
        this.completed = completed;
    }

}
