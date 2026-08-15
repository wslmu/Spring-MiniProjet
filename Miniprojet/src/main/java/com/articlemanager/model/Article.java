 package com.articlemanager.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

public class Article {
    private int id;
    private String description;
    private BigDecimal price;
    private Date expiryDate;
    private int stockQuantity;
    private int createdBy;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    public Article() {
    }
    
    public Article(String description, BigDecimal price, Date expiryDate, int stockQuantity, int createdBy) {
        this.description = description;
        this.price = price;
        this.expiryDate = expiryDate;
        this.stockQuantity = stockQuantity;
        this.createdBy = createdBy;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
}