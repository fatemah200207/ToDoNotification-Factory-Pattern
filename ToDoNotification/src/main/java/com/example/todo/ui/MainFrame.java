package com.example.todo.ui;

import com.example.todo.model.ToDoItem;
import com.example.todo.model.ToDoManager;
import com.example.todo.notification.NotificationListener;
import com.example.todo.notification.NotificationManager;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame implements NotificationListener {
    private final DefaultListModel<ToDoItem> todoListModel = new DefaultListModel<>();
    private final JList<ToDoItem> todoJList = new JList<>(todoListModel);

    private final DefaultListModel<String> notifModel = new DefaultListModel<>();
    private final JList<String> notifJList = new JList<>(notifModel);

    public MainFrame() {
        super("ToDo Manager with Factory Pattern");
        initComponents();
        NotificationManager.getInstance().addListener(this);
        loadData();
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(750, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // Top: add panel with type selection
        JPanel addPanel = new JPanel(new BorderLayout(5, 5));
        JTextField txtTitle = new JTextField();
        
        // ComboBox for selecting item type (Factory Pattern)
        String[] itemTypes = {"Basic", "Urgent", "Routine"};
        JComboBox<String> typeComboBox = new JComboBox<>(itemTypes);
        
        JButton btnAdd = new JButton("Add");
        
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.add(new JLabel("Title: "), BorderLayout.WEST);
        inputPanel.add(txtTitle, BorderLayout.CENTER);
        
        JPanel typePanel = new JPanel(new BorderLayout(5, 5));
        typePanel.add(new JLabel("Type: "), BorderLayout.WEST);
        typePanel.add(typeComboBox, BorderLayout.CENTER);
        typePanel.add(btnAdd, BorderLayout.EAST);
        
        addPanel.add(inputPanel, BorderLayout.CENTER);
        addPanel.add(typePanel, BorderLayout.SOUTH);
        addPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // Center: todo list and actions
        todoJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane todoScroll = new JScrollPane(todoJList);
        todoScroll.setBorder(BorderFactory.createTitledBorder("To-Do Items"));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnComplete = new JButton("Complete");
        JButton btnDelete = new JButton("Delete");
        actions.add(btnComplete);
        actions.add(btnDelete);

        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.add(todoScroll, BorderLayout.CENTER);
        leftPanel.add(actions, BorderLayout.SOUTH);

        // Right: notifications
        notifJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane notifScroll = new JScrollPane(notifJList);
        notifScroll.setBorder(BorderFactory.createTitledBorder("Notifications"));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, notifScroll);
        split.setDividerLocation(450);

        add(addPanel, BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);

        // Action listeners
        btnAdd.addActionListener(e -> {
            String title = txtTitle.getText().trim();
            String selectedType = (String) typeComboBox.getSelectedItem();
            
            if (!title.isEmpty() && selectedType != null) {
                // Use Factory Pattern to create item
                ToDoItem item = ToDoManager.getInstance().addItem(selectedType, title, "");
                if (item != null) {
                    todoListModel.addElement(item);
                    txtTitle.setText("");
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a title", 
                    "Input Required", 
                    JOptionPane.WARNING_MESSAGE);
            }
        });

        btnDelete.addActionListener(e -> {
            ToDoItem sel = todoJList.getSelectedValue();
            if (sel != null) {
                boolean ok = ToDoManager.getInstance().removeItem(sel.getId());
                if (ok) todoListModel.removeElement(sel);
            }
        });

        btnComplete.addActionListener(e -> {
            ToDoItem sel = todoJList.getSelectedValue();
            if (sel != null) {
                boolean ok = ToDoManager.getInstance().markComplete(sel.getId());
                if (ok) todoJList.repaint();
            }
        });

        // double-click to view details
        todoJList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    ToDoItem sel = todoJList.getSelectedValue();
                    if (sel != null) {
                        JOptionPane.showMessageDialog(MainFrame.this,
                                "Title: " + sel.getTitle() + 
                                "\nType: " + sel.getType() +
                                "\nCreated: " + sel.getCreatedAt() +
                                "\nCompleted: " + sel.isCompleted(),
                                "Item Details",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });
    }

    private void loadData() {
        todoListModel.clear();
        for (ToDoItem it : ToDoManager.getInstance().getAll()) {
            todoListModel.addElement(it);
        }
    }

    @Override
    public void onNotification(String message) {
        // add to top of notification list
        notifModel.add(0, message);
        // small popup (comment out if too noisy)
        JOptionPane.showMessageDialog(this, message, "Notification", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame f = new MainFrame();
            f.setVisible(true);
        });
    }
}