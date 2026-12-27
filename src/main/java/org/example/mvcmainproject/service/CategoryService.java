package org.example.mvcmainproject.service;
import org.example.mvcmainproject.model.Category;
import java.util.List;
public interface CategoryService {
    List<Category> getAllCategories();
    Category saveCategory(Category category);
    Category getCategoryById(Long id);
    void deleteCategory(Long id);
}
