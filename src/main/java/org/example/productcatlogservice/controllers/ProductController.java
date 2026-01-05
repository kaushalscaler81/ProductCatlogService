package org.example.productcatlogservice.controllers;

import org.example.productcatlogservice.dtos.CategoryDto;
import org.example.productcatlogservice.dtos.ProductDto;
import org.example.productcatlogservice.exception.ProductNotFoundException;
import org.example.productcatlogservice.model.Category;
import org.example.productcatlogservice.model.Product;
import org.example.productcatlogservice.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private IProductService productService;

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        Product product = productService.createProduct(from(productDto));
        return new ResponseEntity<>(from(product), HttpStatusCode.valueOf(201));
    }

    @GetMapping
    public List<ProductDto> getAllProducts() {
        return from(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        try {

            if (id <= 0) {
                throw new IllegalArgumentException("Product id must be greater than zero");
            }
            Product product = productService.getProductById(id);
            if (product != null) {
                return new ResponseEntity<>(from(product), HttpStatusCode.valueOf(200));
            } else {
                throw new ProductNotFoundException("Product not found with id: " + id);
            }
        } catch (
                Exception e) {
            return new ResponseEntity("Error: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ProductDto updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
        Product updatedProduct = productService.updateProduct(id, from(productDto));
        return from(updatedProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    private ProductDto from (Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setImageUrl(product.getImageUrl());
        productDto.setId(product.getId());
        if(product.getCategory() != null) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setName(product.getCategory().getName());
            categoryDto.setId(product.getCategory().getId());
            categoryDto.setDescription(product.getCategory().getDescription());
            productDto.setCategory(categoryDto);
        }
        return productDto;
    }

    private Product from(ProductDto productDto) {
        Product product = new Product();
        product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setImageUrl(productDto.getImageUrl());
        product.setDescription(productDto.getDescription());
        if(productDto.getCategory() != null) {
            Category category = new Category();
            category.setId(productDto.getCategory().getId());
            category.setName(productDto.getCategory().getName());
            product.setCategory(category);
        }
        return product;
    }

    private List<ProductDto> from(List<Product> products) {
        return products.stream().map(this::from).toList();
//        List<ProductDto> productDtos = new ArrayList<>();
//        for (Product product : products) {
//            productDtos.add(from(product));
//        }
//        return productDtos;
    }
}
