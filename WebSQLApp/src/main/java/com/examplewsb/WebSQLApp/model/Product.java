package com.examplewsb.WebSQLApp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "productdetails")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int prodId;

    @NotBlank(message = "Product name cannot be blank")
    @Column(name = "PRODNAME")
    private String prodName;

    @Column(name = "PRICE")
    private int price;

    @Column(name = "DESCRIPTION")
    private String description;

    // No-arg constructor required by JPA
    public Product() {
    }

    // Constructor without prodId (for creation)
    public Product(String prodName, int price, String description) {
        this.prodName = prodName;
        this.price = price;
        this.description = description;
    }

    // Optional: Constructor with prodId (for testing or internal use)
//    public Product(int prodId, String prodName, int price, String description) {
//        this.prodId = prodId;
//        this.prodName = prodName;
//        this.price = price;
//        this.description = description;
//    }

    public int getProdId() {
        return prodId;
    }

    public void setProdId(int prodId) {
        this.prodId = prodId;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Product{" +
                "prodId=" + prodId +
                ", prodName='" + prodName + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                '}';
    }
}