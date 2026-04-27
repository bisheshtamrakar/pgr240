package com.example.dto;

/**
 * DTO for passing product data between Service and DAO layers.
 */
public class ProductDTO {

    private Long id;
    private String name;
    private String title;
    private double price;
    private String imageUrl;
    private String notes;

    public ProductDTO() {}

    public ProductDTO(String name, String title, double price, String imageUrl, String notes) {
        this.name = name;
        this.title = title;
        this.price = price;
        this.imageUrl = imageUrl;
        this.notes = notes;
    }

    public ProductDTO(Long id, String name, String title, double price, String imageUrl, String notes) {
        this.id = id;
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