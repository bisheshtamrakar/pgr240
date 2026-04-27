package com.example.model;

/**
 * Product model - represents a product with name, title, price, image URL and notes.
 */
public class Product {

    private Long id;
    private String name;
    private String title;
    private double price;
    private String imageUrl;
    private String notes;

    public Product() {}

    public Product(String name, String title, double price, String imageUrl, String notes) {
        this.name = name;
        this.title = title;
        this.price = price;
        this.imageUrl = imageUrl;
        this.notes = notes;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}