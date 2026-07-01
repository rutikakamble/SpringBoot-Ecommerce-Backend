package com.rutika.ecommerce.controller;

import java.io.File;



import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import com.rutika.ecommerce.dto.ProductDTO;
import com.rutika.ecommerce.entity.Product;
import com.rutika.ecommerce.response.ApiResponse;
import com.rutika.ecommerce.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;
    
 
    // 🔥 PRO LEVEL: ADD PRODUCT WITH IMAGE
    @PostMapping(value="/add", consumes="multipart/form-data")
    public ResponseEntity<?> addProduct(

            @RequestParam("productName") String productName,

            @RequestParam("brand") String brand,

            @RequestParam("price") double price,

            @RequestParam("quantity") int quantity,

            @RequestParam("category") String category,

            @RequestParam("imageFile") MultipartFile imageFile

    ) throws IOException {

        // folder create
    	String uploadDir =
    	        System.getProperty("user.dir")
    	        + File.separator
    	        + "src"
    	        + File.separator
    	        + "main"
    	        + File.separator
    	        + "resources"
    	        + File.separator
    	        + "static"
    	        + File.separator
    	        + "images"
    	        + File.separator;

    	File directory = new File(uploadDir);

    	if (!directory.exists()) {

    	    directory.mkdirs();
    	}

    	String fileName =
    	        System.currentTimeMillis()
    	        + "_"
    	        + imageFile.getOriginalFilename();

    	File destination = new File(uploadDir + fileName);
    	
    	System.out.println(destination.getAbsolutePath());

    	imageFile.transferTo(destination);

        // entity set
        Product product = new Product();
        product.setProductName(productName);
        product.setBrand(brand);
        product.setPrice(price);
        product.setQuantity(quantity);
        product.setCategory(category);
        product.setImageName(fileName);

        return ResponseEntity.ok(
                new ApiResponse<>("SUCCESS", "Product added successfully", service.addProduct(product))
        );
    }

    // GET ALL PRODUCTS
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // FILTER
    @GetMapping("/filter")
    public List<Product> filterProducts(
            @RequestParam String category,
            @RequestParam Double price) {
        return service.getByCategoryAndPrice(category, price);
    }

    // GET BY ID (FIXED SAFE VERSION)
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id) {
        return service.getProductById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable Integer id,
                                 @Valid @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Integer id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

    // SORT
    @GetMapping("/sort")
    public List<Product> getProductsSortedByPrice() {
        return service.getProductsSortedByPrice();
    }

    // SEARCH BRAND
    @GetMapping("/search/brand/{brand}")
    public List<Product> searchByBrand(@PathVariable String brand) {
        return service.searchProductByBrand(brand);
    }

    // DTO
    @GetMapping("/dto")
    public ApiResponse<List<ProductDTO>> getAllProductDTOs() {
        List<ProductDTO> products = service.getAllProductDTOs();

        return new ApiResponse<>(
                "SUCCESS",
                "Products fetched successfully",
                products
        );
    }

    // PAGINATION
    @GetMapping("/page")
    public Page<Product> getProductsWithPagination(
            @RequestParam int page,
            @RequestParam int size) {
        return service.getProductsWithPagination(page, size);
    }

    // PRICE FILTER
    @GetMapping("/price/less-than/{price}")
    public List<Product> getByPrice(@PathVariable Double price) {
        return service.getProductsBelowPrice(price);
    }

    // CATEGORY FILTER
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return service.getProductsByCategory(category);
    }

    // SEARCH NAME
    @GetMapping("/search/name/{name}")
    public List<Product> searchByName(@PathVariable String name) {
        return service.searchByProductName(name);
    }
    
}