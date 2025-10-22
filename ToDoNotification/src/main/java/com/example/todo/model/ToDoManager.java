package com.example.todo.model;

import com.example.todo.notification.NotificationManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ToDoManager {
    private final List<ToDoItem> items = new ArrayList<>();
    private final ToDoItemFactory factory = new ToDoItemFactory(); // Factory instance

    private ToDoManager() {}

    private static class Holder { 
        private static final ToDoManager INSTANCE = new ToDoManager(); 
    }
    
    public static ToDoManager getInstance() { 
        return Holder.INSTANCE; 
    }

    
    public synchronized ToDoItem addItem(String itemType, String title, String description) {
        ToDoItem item = factory.createToDoItem(itemType, title, description);
        
        if (item != null) {
            items.add(item);
            NotificationManager.getInstance().notify(
                "Added: " + title + " [" + item.getType() + "]"
            );
        } else {
            NotificationManager.getInstance().notify(
                "Failed to add item: Invalid type '" + itemType + "'"
            );
        }
        
        return item;
    }
    
   
    public synchronized ToDoItem addItem(String title, String description) {
        return addItem("Basic", title, description);
    }

    public synchronized boolean removeItem(String id) {
        Optional<ToDoItem> opt = items.stream()
            .filter(i -> i.getId().equals(id))
            .findFirst();
            
        if (opt.isPresent()) {
            ToDoItem removed = opt.get();
            items.remove(removed);
            NotificationManager.getInstance().notify(
                "Removed: " + removed.getTitle() + " [" + removed.getType() + "]"
            );
            return true;
        }
        return false;
    }

    public synchronized boolean markComplete(String id) {
        for (ToDoItem i : items) {
            if (i.getId().equals(id) && !i.isCompleted()) {
                i.markComplete();
                NotificationManager.getInstance().notify(
                    "Completed: " + i.getTitle() + " [" + i.getType() + "]"
                );
                return true;
            }
        }
        return false;
    }

    public synchronized List<ToDoItem> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(items));
    }

    public synchronized void clearAll() {
        items.clear();
    }
}