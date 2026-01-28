package com.documentsapp.view;

import com.documentsapp.model.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.time.LocalDate;

public class DocumentDialog {
    private final String type;
    private final Stage parentStage;
    
    public DocumentDialog(String type, Stage parentStage) {
        this.type = type;
        this.parentStage = parentStage;
    }
    
    public Invoice showInvoiceDialog() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(parentStage);
        dialog.setTitle("Создать накладную");
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField numberField = new TextField();
        DatePicker datePicker = new DatePicker(LocalDate.now());
        TextField userField = new TextField();
        TextField amountField = new TextField();
        TextField currencyField = new TextField();
        TextField exchangeRateField = new TextField();
        TextField productField = new TextField();
        TextField quantityField = new TextField();
        
        grid.add(new Label("Номер:"), 0, 0);
        grid.add(numberField, 1, 0);
        grid.add(new Label("Дата:"), 0, 1);
        grid.add(datePicker, 1, 1);
        grid.add(new Label("Пользователь:"), 0, 2);
        grid.add(userField, 1, 2);
        grid.add(new Label("Сумма:"), 0, 3);
        grid.add(amountField, 1, 3);
        grid.add(new Label("Валюта:"), 0, 4);
        grid.add(currencyField, 1, 4);
        grid.add(new Label("Курс валюты:"), 0, 5);
        grid.add(exchangeRateField, 1, 5);
        grid.add(new Label("Товар:"), 0, 6);
        grid.add(productField, 1, 6);
        grid.add(new Label("Количество:"), 0, 7);
        grid.add(quantityField, 1, 7);
        
        Button okButton = new Button("OK");
        Button cancelButton = new Button("Отмена");
        
        grid.add(okButton, 0, 8);
        grid.add(cancelButton, 1, 8);
        
        final Invoice[] result = new Invoice[1];
        
        okButton.setOnAction(e -> {
            try {
                Invoice invoice = new Invoice(
                    numberField.getText(),
                    datePicker.getValue(),
                    userField.getText(),
                    Double.parseDouble(amountField.getText()),
                    currencyField.getText(),
                    Double.parseDouble(exchangeRateField.getText()),
                    productField.getText(),
                    Double.parseDouble(quantityField.getText())
                );
                result[0] = invoice;
                dialog.close();
            } catch (NumberFormatException ex) {
                showError("Ошибка ввода", "Проверьте правильность числовых полей");
            }
        });
        
        cancelButton.setOnAction(e -> dialog.close());
        
        Scene scene = new Scene(grid);
        dialog.setScene(scene);
        dialog.showAndWait();
        
        return result[0];
    }
    
    public Payment showPaymentDialog() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(parentStage);
        dialog.setTitle("Создать платёжку");
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField numberField = new TextField();
        DatePicker datePicker = new DatePicker(LocalDate.now());
        TextField userField = new TextField();
        TextField amountField = new TextField();
        TextField employeeField = new TextField();
        
        grid.add(new Label("Номер:"), 0, 0);
        grid.add(numberField, 1, 0);
        grid.add(new Label("Дата:"), 0, 1);
        grid.add(datePicker, 1, 1);
        grid.add(new Label("Пользователь:"), 0, 2);
        grid.add(userField, 1, 2);
        grid.add(new Label("Сумма:"), 0, 3);
        grid.add(amountField, 1, 3);
        grid.add(new Label("Сотрудник:"), 0, 4);
        grid.add(employeeField, 1, 4);
        
        Button okButton = new Button("OK");
        Button cancelButton = new Button("Отмена");
        
        grid.add(okButton, 0, 5);
        grid.add(cancelButton, 1, 5);
        
        final Payment[] result = new Payment[1];
        
        okButton.setOnAction(e -> {
            try {
                Payment payment = new Payment(
                    numberField.getText(),
                    datePicker.getValue(),
                    userField.getText(),
                    Double.parseDouble(amountField.getText()),
                    employeeField.getText()
                );
                result[0] = payment;
                dialog.close();
            } catch (NumberFormatException ex) {
                showError("Ошибка ввода", "Проверьте правильность числовых полей");
            }
        });
        
        cancelButton.setOnAction(e -> dialog.close());
        
        Scene scene = new Scene(grid);
        dialog.setScene(scene);
        dialog.showAndWait();
        
        return result[0];
    }
    
    public PaymentRequest showPaymentRequestDialog() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(parentStage);
        dialog.setTitle("Создать заявку на оплату");
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField numberField = new TextField();
        DatePicker datePicker = new DatePicker(LocalDate.now());
        TextField userField = new TextField();
        TextField counterpartyField = new TextField();
        TextField amountField = new TextField();
        TextField currencyField = new TextField();
        TextField exchangeRateField = new TextField();
        TextField commissionField = new TextField();
        
        grid.add(new Label("Номер:"), 0, 0);
        grid.add(numberField, 1, 0);
        grid.add(new Label("Дата:"), 0, 1);
        grid.add(datePicker, 1, 1);
        grid.add(new Label("Пользователь:"), 0, 2);
        grid.add(userField, 1, 2);
        grid.add(new Label("Контрагент:"), 0, 3);
        grid.add(counterpartyField, 1, 3);
        grid.add(new Label("Сумма:"), 0, 4);
        grid.add(amountField, 1, 4);
        grid.add(new Label("Валюта:"), 0, 5);
        grid.add(currencyField, 1, 5);
        grid.add(new Label("Курс валюты:"), 0, 6);
        grid.add(exchangeRateField, 1, 6);
        grid.add(new Label("Комиссия:"), 0, 7);
        grid.add(commissionField, 1, 7);
        
        Button okButton = new Button("OK");
        Button cancelButton = new Button("Отмена");
        
        grid.add(okButton, 0, 8);
        grid.add(cancelButton, 1, 8);
        
        final PaymentRequest[] result = new PaymentRequest[1];
        
        okButton.setOnAction(e -> {
            try {
                PaymentRequest request = new PaymentRequest(
                    numberField.getText(),
                    datePicker.getValue(),
                    userField.getText(),
                    counterpartyField.getText(),
                    Double.parseDouble(amountField.getText()),
                    currencyField.getText(),
                    Double.parseDouble(exchangeRateField.getText()),
                    Double.parseDouble(commissionField.getText())
                );
                result[0] = request;
                dialog.close();
            } catch (NumberFormatException ex) {
                showError("Ошибка ввода", "Проверьте правильность числовых полей");
            }
        });
        
        cancelButton.setOnAction(e -> dialog.close());
        
        Scene scene = new Scene(grid);
        dialog.setScene(scene);
        dialog.showAndWait();
        
        return result[0];
    }
    
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}