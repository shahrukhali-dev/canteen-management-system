package com.canteen.controller;


import com.canteen.dto.ProductAdminResponseDTO;
import com.canteen.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/products")
public class AdminProductController {
    private final ProductService productService;

    public AdminProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping
    public ResponseEntity<List<ProductAdminResponseDTO>> getAllProductsForAdmin() {
        List<ProductAdminResponseDTO> products = productService.getAllProductsForAdmin();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductAdminResponseDTO> getProductByIdForAdmin(@PathVariable Long id) {
        ProductAdminResponseDTO product = productService.getProductByIdForAdmin(id);
        return ResponseEntity.ok(product);
    }

}
