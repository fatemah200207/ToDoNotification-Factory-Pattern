package com.example.todo.model;

public class ToDoItemFactory {
    

    public ToDoItem createToDoItem(String itemType, String title, String description) {
        if (itemType == null || itemType.trim().isEmpty()) {
            return null;
        }
        
        if (itemType.equalsIgnoreCase("Basic")) {
            return new BasicToDoItem(title, description);
        } else if (itemType.equalsIgnoreCase("Urgent")) {
            return new UrgentToDoItem(title, description);
        } else if (itemType.equalsIgnoreCase("Routine")) {
            return new RoutineToDoItem(title, description);
        }
        
        return null; // Unknown type
    }
}