package com.documentsapp.model;

import java.time.LocalDate;

public class Invoice extends Document {
    private String currency;
    private double exchangeRate;
    private String product;
    private double quantity;
    
    public Invoice() {
        super();
    }
    
    public Invoice(String number, LocalDate date, String user, double amount,
                   String currency, double exchangeRate, String product, double quantity) {
        super(number, date, user, amount);
        this.currency = currency;
        this.exchangeRate = exchangeRate;
        this.product = product;
        this.quantity = quantity;
    }
    
    @Override
    public String getType() {
        return "Накладная";
    }
    
    @Override
    public String getDisplayName() {
        return String.format("Накладная от %s номер %s", 
            date.toString(), number);
    }
    
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    
    public double getExchangeRate() { return exchangeRate; }
    public void setExchangeRate(double exchangeRate) { this.exchangeRate = exchangeRate; }
    
    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }
    
    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
}