package com.documentsapp.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.LocalDate;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "type"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Invoice.class, name = "invoice"),
    @JsonSubTypes.Type(value = Payment.class, name = "payment"),
    @JsonSubTypes.Type(value = PaymentRequest.class, name = "payment_request")
})
public abstract class Document {
    protected String number;
    protected LocalDate date;
    protected String user;
    protected double amount;
    
    public Document() {}
    
    public Document(String number, LocalDate date, String user, double amount) {
        this.number = number;
        this.date = date;
        this.user = user;
        this.amount = amount;
    }
    
    public abstract String getType();
    public abstract String getDisplayName();
    
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    
    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    @Override
    public String toString() {
        return getDisplayName();
    }
}