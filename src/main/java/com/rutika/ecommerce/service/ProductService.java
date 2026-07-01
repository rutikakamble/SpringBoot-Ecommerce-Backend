package com.rutika.ecommerce.service;

import java.util.List;


import com.rutika.ecommerce.dto.ProductDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.time.LocalDateTime;

import com.rutika.ecommerce.entity.Product;
import com.rutika.ecommerce.exception.ProductNotFoundException;
import com.rutika.ecommerce.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    // ADD PRODUCT
    public Product addProduct(Product product) {

        product.setCreatedAt(LocalDateTime.now());

        product.setUpdatedAt(LocalDateTime.now());

        return repository.save(product);
    }

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {

        List<Product> products = repository.findAll();

        products.forEach(product -> {

            if (product.getImageName() != null) {

                product.setImageUrl(

                        "http://localhost:8080/images/"

                                + product.getImageName()
                );
            }

        });

        return products;
    }

    // GET PRODUCT BY ID (FIXED)
    public Product getProductById(Integer id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with id: " + id)
                );

        if (product.getImageName() != null) {

            product.setImageUrl(
                    "http://localhost:8080/images/"
                            + product.getImageName()
            );
        }

        return product;
    }

    // UPDATE PRODUCT (FIXED)
    public Product updateProduct(Integer id, Product product) {

        Product existingProduct = repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with id: " + id)
                );

        existingProduct.setProductName(product.getProductName());
        existingProduct.setBrand(product.getBrand());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setUpdatedAt(LocalDateTime.now());

        return repository.save(existingProduct);
    }

    // DELETE PRODUCT (SAFE VERSION)
    public void deleteProduct(Integer id) {

        Product existingProduct = repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with id: " + id)
                );

        repository.delete(existingProduct);
    }
    
    public Page<Product> getProductsWithPagination(int page, int size) {

        return repository.findAll(PageRequest.of(page, size));
    }
    
    public List<Product> getProductsBelowPrice(Double price) {
        return repository.findByPriceLessThan(price);
    }
    
    public List<Product> getByCategoryAndPrice(String category, Double price) {
        return repository.findByCategoryAndPriceLessThan(category, price);
    }
    
    public List<Product> getProductsByCategory(String category) {
        return repository.findByCategory(category);
    }
    
    public List<Product> searchByProductName(String productName) {
        return repository.findByProductNameContaining(productName);
    }
    
    public List<Product> getProductsSortedByPrice() {

        return repository.findAll(
                Sort.by(Sort.Direction.ASC, "price")
        );
    }
    
    public List<Product> searchProductByBrand(String brand) {

        return repository.findByBrand(brand);
    }
    
    public List<ProductDTO> getAllProductDTOs() {

        List<Product> products = repository.findAll();

        return products.stream().map(product -> {

            ProductDTO dto = new ProductDTO();

            dto.setProductId(product.getProductId());
            dto.setProductName(product.getProductName());
            dto.setBrand(product.getBrand());
            dto.setPrice(product.getPrice());

            return dto;

        }).toList();
    }
}