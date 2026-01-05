package org.example.productcatlogservice.services;

import org.example.productcatlogservice.model.Product;

import java.util.List;

public interface IProductService {
    public Product createProduct(Product product);
    public Product getProductById(Long id);
    public List<Product> getAllProducts();
    public void deleteProduct(Long id);
    public Product updateProduct(Long id, Product product);
}
