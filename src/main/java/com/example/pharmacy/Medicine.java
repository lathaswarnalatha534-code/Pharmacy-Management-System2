package com.example.pharmacy;

public class Medicine {
    private int id, quantity;
    private String name, category;
    private double price;

    public Medicine(int id, String name, String category, double price, int quantity) {
        this.id=id; this.name=name; this.category=category; this.price=price; this.quantity=quantity;
    }
    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getCategory(){ return category; }
    public double getPrice(){ return price; }
    public int getQuantity(){ return quantity; }
    public void setName(String v){ name=v; }
    public void setCategory(String v){ category=v; }
    public void setPrice(double v){ price=v; }
    public void setQuantity(int v){ quantity=v; }
}
