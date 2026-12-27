package org.example.mvcmainproject.service;
import org.example.mvcmainproject.model.Product;
import org.example.mvcmainproject.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductServiceImpl implements ProductsService{
    private final ProductRepository productRepository;
    public ProductServiceImpl(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    @Override
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    @Override
    public Product saveProduct(Product product){
        return productRepository.save(product);
    }
    @Override
    public Product getProductById(Long id){
        return productRepository.findById(id).orElse(null);
    }
    @Override
    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
    @Override
    public List<Product> searchProducts(String keyword,Long categoryId){
        boolean hasKeyword = keyword != null && !keyword.isBlank();
        boolean hasCategory = categoryId != null;
        if (hasKeyword && hasCategory){
            return productRepository.findByNameContainingIgnoreCaseAndCategoryId(keyword, categoryId);
        } else if(hasKeyword) {
            return productRepository.findByNameContainingIgnoreCase(keyword);
        } else if(hasCategory){
            return productRepository.findByCategoryId(categoryId);
        }
        return productRepository.findAll();
    }
}
