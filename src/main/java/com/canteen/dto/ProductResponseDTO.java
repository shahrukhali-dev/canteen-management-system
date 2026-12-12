package com.canteen.dto;

import java.math.BigDecimal;

public class ProductResponseDTO {
    private String productName;
    private BigDecimal sellingPrice;
    private String category;

    public ProductResponseDTO(String productName, BigDecimal sellingPrice, String category) {

        this.productName = productName;
        this.sellingPrice = sellingPrice;
        this.category = category;

    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

}
