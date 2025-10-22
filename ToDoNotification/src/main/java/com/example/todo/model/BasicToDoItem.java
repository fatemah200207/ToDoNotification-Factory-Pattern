package com.example.todo.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

// Concrete Product 1
public class BasicToDoItem implements ToDoItem, Serializable {
    private final String id;
    private String title;
    private String description;
    private boolean completed;
    private final LocalDateTime createdAt;
    private LocalDateTime completedAt;

    public BasicToDoItem(String title, String description) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.completed = false;
        this.createdAt = LocalDateTime.now();
    }

    @Override
    public String getId() { return id; }
    
    @Override
    public String getTitle() { return title; }
    
    @Override
    public void setTitle(String t) { this.title = t; }
    
    @Override
    public String getDescription() { return description; }
    
    @Override
    public void setDescription(String d) { this.description = d; }
    
    @Override
    public boolean isCompleted() { return completed; }
    
    @Override
    public LocalDateTime getCreatedAt() { return createdAt; }
    
    @Override
    public LocalDateTime getCompletedAt() { return completedAt; }
    
    @Override
    public String getType() { return "Basic"; }

    @Override
    public void markComplete() {
        if (!completed) {
            completed = true;
            completedAt = LocalDateTime.now();
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (Basic)", completed ? "X" : " ", title);
    }
}