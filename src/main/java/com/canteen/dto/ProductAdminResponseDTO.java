package com.canteen.dto;

import java.math.BigDecimal;

public class ProductAdminResponseDTO {
    private Long id;
    private String productName;
    private BigDecimal purchasePrice;
    private BigDecimal sellingPrice;
    private Integer stockQuantity;
    private String category;

    public ProductAdminResponseDTO(Long id, String productName, BigDecimal purchasePrice, BigDecimal sellingPrice,Integer stockQuantity,String category) {

        this.id = id;
        this.productName = productName;
        this.purchasePrice = purchasePrice;
        this.sellingPrice = sellingPrice;
        this.stockQuantity = stockQuantity;
        this.category = category;

    }

    public Long getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public String getCategory() {
        return category;
    }
}
