package com.documentsapp.service;

import com.documentsapp.model.Document;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DocumentRepository {
    private List<Document> documents = new ArrayList<>();
    private final ObjectMapper objectMapper;
    
    public DocumentRepository() {
        this.objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }
    
    public void addDocument(Document document) {
        documents.add(document);
    }
    
    public List<Document> getAllDocuments() {
        return new ArrayList<>(documents);
    }
    
    public void removeDocuments(List<Document> documentsToRemove) {
        documents.removeAll(documentsToRemove);
    }
    
    public void saveToFile(Document document, Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Сохранить документ");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("JSON файлы", "*.json")
        );
        
        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            try {
                objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, document);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public Document loadFromFile(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Загрузить документ");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("JSON файлы", "*.json")
        );
        
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            try {
                return objectMapper.readValue(file, Document.class);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}