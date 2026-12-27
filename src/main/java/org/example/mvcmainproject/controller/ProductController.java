package org.example.mvcmainproject.controller;
import org.example.mvcmainproject.service.ProductsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;
import org.example.mvcmainproject.model.Product;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductsService productsService;

    public ProductController(ProductsService productsService){
        this.productsService=productsService;
   

    }
    @GetMapping
    public List<Product> listProducts(
        @RequestParam(required = false) String keyword,
        @RequestParam(required = false) Long categoryId
        ) {
            return productsService.searchProducts(keyword, categoryId);
    }

    @PostMapping
    public Product saveProduct(@RequestBody Product product){
        return productsService.saveProduct(product);
        
    }
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productsService.deleteProduct(id);
        
    }
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return productsService.getProductById(id);
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,@RequestBody Product product){
        product.setId(id);
        return productsService.saveProduct(product);
    }  
    
    
}
