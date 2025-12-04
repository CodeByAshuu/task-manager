package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.storage.FileStorage;

import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private List<Task> tasks;
    private FileStorage storage;

    public TaskService() {
        storage = new FileStorage("tasks.db");
        tasks = storage.load();
        if (tasks == null) tasks = new ArrayList<>();
    }

    public void addTask(String title) {
        int id = tasks.size() + 1;
        Task task = new Task(id, title);
        tasks.add(task);
        storage.save(tasks);
    }

    public void completeTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.markCompleted();
                storage.save(tasks);
                return;
            }
        }
    }

    public List<Task> getAllTasks() {
        return tasks;
    }
}
