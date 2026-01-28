package com.documentsapp.controller;

import com.documentsapp.model.*;
import com.documentsapp.service.DocumentRepository;
import com.documentsapp.view.DocumentDialog;
import com.documentsapp.view.PreviewDialog;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class MainController {
    @FXML private TableView<Document> documentsTable;
    @FXML private TableColumn<Document, String> nameColumn;
    @FXML private TableColumn<Document, Boolean> selectColumn;
    @FXML private Button createInvoiceButton;
    @FXML private Button createPaymentButton;
    @FXML private Button createPaymentRequestButton;
    @FXML private Button saveButton;
    @FXML private Button loadButton;
    @FXML private Button previewButton;
    @FXML private Button deleteButton;
    @FXML private VBox mainContainer;
    
    private DocumentRepository repository;
    private ObservableList<Document> documents;
    
    public void initialize() {
        repository = new DocumentRepository();
        documents = FXCollections.observableArrayList();
        documentsTable.setItems(documents);
        
        nameColumn.setCellValueFactory(data -> 
            new javafx.beans.property.SimpleStringProperty(data.getValue().getDisplayName()));
        
        selectColumn.setCellFactory(col -> new TableCell<Document, Boolean>() {
            private final CheckBox checkBox = new CheckBox();
            
            {
                checkBox.setOnAction(e -> {
                    Document doc = getTableRow().getItem();
                    if (doc != null) {
                    }
                });
            }
            
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(checkBox);
                }
            }
        });
        
        setupResponsiveLayout();
    }
    
    @FXML
    private void createInvoice() {
        DocumentDialog dialog = new DocumentDialog("Накладная", getStage());
        Invoice invoice = dialog.showInvoiceDialog();
        if (invoice != null) {
            repository.addDocument(invoice);
            documents.setAll(repository.getAllDocuments());
        }
    }
    
    @FXML
    private void createPayment() {
        DocumentDialog dialog = new DocumentDialog("Платёжка", getStage());
        Payment payment = dialog.showPaymentDialog();
        if (payment != null) {
            repository.addDocument(payment);
            documents.setAll(repository.getAllDocuments());
        }
    }
    
    @FXML
    private void createPaymentRequest() {
        DocumentDialog dialog = new DocumentDialog("Заявка на оплату", getStage());
        PaymentRequest request = dialog.showPaymentRequestDialog();
        if (request != null) {
            repository.addDocument(request);
            documents.setAll(repository.getAllDocuments());
        }
    }
    
    @FXML
    private void saveDocument() {
        Document selected = documentsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            repository.saveToFile(selected, getStage());
        }
    }
    
    @FXML
    private void loadDocument() {
        Document doc = repository.loadFromFile(getStage());
        if (doc != null) {
            repository.addDocument(doc);
            documents.setAll(repository.getAllDocuments());
        }
    }
    
    @FXML
    private void previewDocument() {
        Document selected = documentsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            PreviewDialog preview = new PreviewDialog(selected, getStage());
            preview.show();
        }
    }
    
    @FXML
    private void deleteSelected() {
        ObservableList<Document> selectedItems = documentsTable.getSelectionModel().getSelectedItems();
        if (!selectedItems.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Удаление документов");
            alert.setHeaderText("Вы уверены, что хотите удалить выбранные документы?");
            alert.setContentText("Будет удалено " + selectedItems.size() + " документов.");
            
            if (alert.showAndWait().get() == ButtonType.OK) {
                repository.removeDocuments(selectedItems);
                documents.setAll(repository.getAllDocuments());
            }
        }
    }
    
    private void setupResponsiveLayout() {
        documentsTable.prefHeightProperty().bind(mainContainer.heightProperty().subtract(100));
        documentsTable.prefWidthProperty().bind(mainContainer.widthProperty());
        
        nameColumn.prefWidthProperty().bind(documentsTable.widthProperty().multiply(0.8));
        selectColumn.prefWidthProperty().bind(documentsTable.widthProperty().multiply(0.2));
    }
    
    private Stage getStage() {
        return (Stage) documentsTable.getScene().getWindow();
    }
}