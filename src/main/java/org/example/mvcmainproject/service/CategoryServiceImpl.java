package org.example.mvcmainproject.service;
import org.example.mvcmainproject.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.example.mvcmainproject.model.Category;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }
    @Override
    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }
    @Override
    public Category saveCategory(Category category){
        return categoryRepository.save(category);
    }
    @Override
    public Category getCategoryById(Long id){
        return categoryRepository.findById(id).orElse(null);
    }
     @Override
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }


}
