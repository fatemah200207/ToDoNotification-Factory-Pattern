package com.example.todo.model;

import java.time.LocalDateTime;

public interface ToDoItem {
    String getId();
    String getTitle();
    void setTitle(String t);
    String getDescription();
    void setDescription(String d);
    boolean isCompleted();
    LocalDateTime getCreatedAt();
    LocalDateTime getCompletedAt();
    void markComplete();
    String getType();
}