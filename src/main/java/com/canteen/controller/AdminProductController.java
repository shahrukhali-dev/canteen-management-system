package com.canteen.controller;


import com.canteen.dto.ProductAdminResponseDTO;
import com.canteen.dto.ProductRequestDTO;
import com.canteen.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/products")
public class AdminProductController {
    private final ProductService productService;

    public AdminProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductAdminResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO requestDTO) {
        ProductAdminResponseDTO adminResponseDTO = productService.createProduct(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(adminResponseDTO);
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

    @PutMapping("/{id}")
    public ResponseEntity<ProductAdminResponseDTO> updateProductForAdmin(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO requestDTO) {
        ProductAdminResponseDTO updatedProduct = productService.updateProductForAdmin(id, requestDTO);

        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductForAdmin(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
