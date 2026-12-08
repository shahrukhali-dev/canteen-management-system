package com.canteen.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "product_name",nullable = false, length = 100)
    private String productName;
    @Column(name = "purchase_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal purchasePrice;
    @Column(name = "selling_price",nullable = false, precision = 10, scale = 2)
    private BigDecimal sellingPrice;
    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;
    @Column(name = "category",nullable = false, length = 50)
    private String category;

    public Product() {
    // No argument constructor
    }
    public Product(String productName, BigDecimal purchasePrice, BigDecimal sellingPrice, Integer stockQuantity, String category) {
        this.productName = productName;
        validatePrice(purchasePrice);
        this.purchasePrice = purchasePrice;
        validatePrice(sellingPrice);
        this.sellingPrice = sellingPrice;
        validateStockQuantity(stockQuantity);
        this.stockQuantity = stockQuantity;
        this.category = category;


    }

    public Long getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        validatePrice(purchasePrice);
        this.purchasePrice = purchasePrice;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        validatePrice(sellingPrice);
        this.sellingPrice = sellingPrice;
    }

    public Integer getStockQuantity() {
        return stockQuantity;

    }

    public void setStockQuantity(Integer stockQuantity) {
        validateStockQuantity(stockQuantity);
        this.stockQuantity = stockQuantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    private void validateStockQuantity(Integer stockQuantity) {
        if (stockQuantity == null || stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be null or negative");
        }
    }

    private void validatePrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be null or negative");
        }
    }


}
