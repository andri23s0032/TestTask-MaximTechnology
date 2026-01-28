package com.documentsapp.model;

import java.time.LocalDate;

public class Payment extends Document {
    private String employee;
    
    public Payment() {
        super();
    }
    
    public Payment(String number, LocalDate date, String user, 
                   double amount, String employee) {
        super(number, date, user, amount);
        this.employee = employee;
    }
    
    @Override
    public String getType() {
        return "Платёжка";
    }
    
    @Override
    public String getDisplayName() {
        return String.format("Платёжка от %s номер %s", 
            date.toString(), number);
    }
    
    public String getEmployee() { return employee; }
    public void setEmployee(String employee) { this.employee = employee; }
}