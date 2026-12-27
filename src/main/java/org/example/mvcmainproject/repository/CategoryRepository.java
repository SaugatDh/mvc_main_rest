package org.example.mvcmainproject.repository;
import org.example.mvcmainproject.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    
}
