package com.example.pharmacy;

import java.time.LocalDateTime;

public class Sale {
    private final String medicineName;
    private final int quantity;
    private final double total;
    private final LocalDateTime date;
    public Sale(String medicineName, int quantity, double total) {
        this.medicineName=medicineName; this.quantity=quantity; this.total=total;
        this.date=LocalDateTime.now();
    }
    public String getMedicineName(){ return medicineName; }
    public int getQuantity(){ return quantity; }
    public double getTotal(){ return total; }
    public LocalDateTime getDate(){ return date; }
}
