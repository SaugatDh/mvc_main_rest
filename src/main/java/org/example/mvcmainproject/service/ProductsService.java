package org.example.mvcmainproject.service;

import org.example.mvcmainproject.model.Product;
import java.util.List;
public interface ProductsService {
    Product saveProduct(Product product);
    List<Product> getAllProducts();
    Product getProductById(Long id);
    void deleteProduct(Long id);
    List<Product> searchProducts(String keyword, Long categoryId);
}
