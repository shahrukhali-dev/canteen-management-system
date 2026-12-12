package com.canteen.service;

import com.canteen.dto.ProductResponseDTO;
import com.canteen.entity.Product;
import com.canteen.exception.ProductNotFoundException;
import com.canteen.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import javax.management.RuntimeErrorException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository=productRepository;
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public List<ProductResponseDTO> getAllProducts() {
        List<Product> products = productRepository.findAll();
        List<ProductResponseDTO> response = new ArrayList<>();

        for (Product product : products) {
            ProductResponseDTO dto = new ProductResponseDTO(
                   product.getProductName(),
                    product.getSellingPrice(),
                    product.getCategory()
            );

            response.add(dto);
}
        return response;
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).
                orElseThrow(()-> new ProductNotFoundException("Product not found with id " + id));

    }

    public Product updateProduct(Long id,Product product) {
        Optional<Product> existingProduct = productRepository.findById(id);
        if (existingProduct.isEmpty()) {
            throw new ProductNotFoundException("Product not found with id " + id);
        }
        existingProduct.get().setPurchasePrice(product.getPurchasePrice());
        existingProduct.get().setProductName(product.getProductName());
        existingProduct.get().setSellingPrice(product.getSellingPrice());
        existingProduct.get().setStockQuantity(product.getStockQuantity());
        existingProduct.get().setCategory(product.getCategory());

        return productRepository.save(existingProduct.get());

    }

    public void deleteProduct(Long id) {
        Optional<Product> product= productRepository.findById(id);
        if (product.isEmpty()) {
            throw new ProductNotFoundException( "Product not found with id " + id);
        }

        productRepository.delete(product.get());

    }
}
