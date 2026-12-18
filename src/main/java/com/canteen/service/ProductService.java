package com.canteen.service;

import com.canteen.dto.ProductAdminResponseDTO;
import com.canteen.dto.ProductRequestDTO;
import com.canteen.dto.ProductResponseDTO;
import com.canteen.entity.Product;
import com.canteen.exception.ProductNotFoundException;
import com.canteen.repository.ProductRepository;
import org.aspectj.asm.IProgramElement;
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

    public ProductAdminResponseDTO createProduct(ProductRequestDTO requestDTO) {
        Product product = new Product();
        product.setProductName(requestDTO.getProductName());
        product.setPurchasePrice(requestDTO.getPurchasePrice());
        product.setSellingPrice(requestDTO.getSellingPrice());
        product.setStockQuantity(requestDTO.getStockQuantity());
        product.setCategory(requestDTO.getCategory());

        Product savedProduct= productRepository.save(product);

        ProductAdminResponseDTO adminResponseDTO = new ProductAdminResponseDTO(
                savedProduct.getId(),
                savedProduct.getProductName(),
                savedProduct.getPurchasePrice(),
                savedProduct.getSellingPrice(),
                savedProduct.getStockQuantity(),
                savedProduct.getCategory()
        );
        return adminResponseDTO;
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

    public List<ProductAdminResponseDTO> getAllProductsForAdmin() {
        List<Product> products=productRepository.findAll();
        return products.stream()
                .map(product -> new ProductAdminResponseDTO(
                        product.getId(),
                        product.getProductName(),
                        product.getPurchasePrice(),
                        product.getSellingPrice(),
                        product.getStockQuantity(),
                        product.getCategory()
                ))
                .toList();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).
                orElseThrow(()-> new ProductNotFoundException("Product not found with id " + id));

    }

    public ProductAdminResponseDTO getProductByIdForAdmin(Long id) {
        Product product = getProductById(id);
        return new ProductAdminResponseDTO(
                product.getId(),
                product.getProductName(),
                product.getPurchasePrice(),
                product.getSellingPrice(),
                product.getStockQuantity(),
                product.getCategory()
        );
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

    public ProductAdminResponseDTO updateProductForAdmin(Long id, ProductRequestDTO requestDTO) {
        Product product = new Product();
        product.setProductName(requestDTO.getProductName());
        product.setPurchasePrice(requestDTO.getPurchasePrice());
        product.setSellingPrice(requestDTO.getSellingPrice());
        product.setStockQuantity(requestDTO.getStockQuantity());
        product.setCategory(requestDTO.getCategory());
        Product updatedProduct = updateProduct(id, product);

        return new ProductAdminResponseDTO(
                updatedProduct.getId(),
                updatedProduct.getProductName(),
                updatedProduct.getPurchasePrice(),
                updatedProduct.getSellingPrice(),
                updatedProduct.getStockQuantity(),
                updatedProduct.getCategory()
        );
    }

    public void deleteProduct(Long id) {
        Optional<Product> product= productRepository.findById(id);
        if (product.isEmpty()) {
            throw new ProductNotFoundException( "Product not found with id " + id);
        }

        productRepository.delete(product.get());

    }
}
