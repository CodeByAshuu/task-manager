package com.example.taskmanager.storage;

import java.io.*;
import java.util.List;

public class FileStorage {

    private final String fileName;

    public FileStorage(String fileName) {
        this.fileName = fileName;
    }

    @SuppressWarnings("unchecked")
    public List load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (List) ois.readObject();
        } catch (Exception e) {
            return null; // first time app runs
        }
    }

    public void save(List data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(data);
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}
