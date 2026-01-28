package com.documentsapp.model;

import java.time.LocalDate;

public class PaymentRequest extends Document {
    private String counterparty;
    private String currency;
    private double exchangeRate;
    private double commission;
    
    public PaymentRequest() {
        super();
    }
    
    public PaymentRequest(String number, LocalDate date, String user, 
                         String counterparty, double amount, String currency,
                         double exchangeRate, double commission) {
        super(number, date, user, amount);
        this.counterparty = counterparty;
        this.currency = currency;
        this.exchangeRate = exchangeRate;
        this.commission = commission;
    }
    
    @Override
    public String getType() {
        return "Заявка на оплату";
    }
    
    @Override
    public String getDisplayName() {
        return String.format("Заявка на оплату от %s номер %s", 
            date.toString(), number);
    }
    
    public String getCounterparty() { return counterparty; }
    public void setCounterparty(String counterparty) { this.counterparty = counterparty; }
    
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    
    public double getExchangeRate() { return exchangeRate; }
    public void setExchangeRate(double exchangeRate) { this.exchangeRate = exchangeRate; }
    
    public double getCommission() { return commission; }
    public void setCommission(double commission) { this.commission = commission; }
}