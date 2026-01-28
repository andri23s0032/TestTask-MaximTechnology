package com.documentsapp.view;

import com.documentsapp.model.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PreviewDialog {
    private final Document document;
    private final Stage parentStage;
    
    public PreviewDialog(Document document, Stage parentStage) {
        this.document = document;
        this.parentStage = parentStage;
    }
    
    public void show() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(parentStage);
        dialog.setTitle("Просмотр документа");
        
        TextArea textArea = new TextArea();
        textArea.setEditable(false);
        textArea.setWrapText(true);
        
        StringBuilder sb = new StringBuilder();
        sb.append("Тип: ").append(document.getType()).append("\n");
        sb.append("Номер: ").append(document.getNumber()).append("\n");
        sb.append("Дата: ").append(document.getDate()).append("\n");
        sb.append("Пользователь: ").append(document.getUser()).append("\n");
        sb.append("Сумма: ").append(document.getAmount()).append("\n");
        
        if (document instanceof Invoice invoice) {
            sb.append("Валюта: ").append(invoice.getCurrency()).append("\n");
            sb.append("Курс валюты: ").append(invoice.getExchangeRate()).append("\n");
            sb.append("Товар: ").append(invoice.getProduct()).append("\n");
            sb.append("Количество: ").append(invoice.getQuantity()).append("\n");
        } else if (document instanceof Payment payment) {
            sb.append("Сотрудник: ").append(payment.getEmployee()).append("\n");
        } else if (document instanceof PaymentRequest request) {
            sb.append("Контрагент: ").append(request.getCounterparty()).append("\n");
            sb.append("Валюта: ").append(request.getCurrency()).append("\n");
            sb.append("Курс валюты: ").append(request.getExchangeRate()).append("\n");
            sb.append("Комиссия: ").append(request.getCommission()).append("\n");
        }
        
        textArea.setText(sb.toString());
        
        Button closeButton = new Button("Закрыть");
        closeButton.setOnAction(e -> dialog.close());
        
        VBox vbox = new VBox(10, textArea, closeButton);
        vbox.setPadding(new javafx.geometry.Insets(10));
        
        Scene scene = new Scene(vbox, 400, 300);
        dialog.setScene(scene);
        dialog.show();
    }
}