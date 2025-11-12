package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CategoryEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {
    public void addCategory(CategoryEntity categoryEntity);
    public List<CategoryEntity> getAllCategories();
    public List<CategoryEntity> searchCategoriesByName(String name);
    List<CategoryEntity> getAllCategoriesForManager();
    List<CategoryEntity> searchCategoriesByNameForManager(String name);
    public Long countCategories();
    public CategoryEntity getCategoryById(Long id);
    public void deleteCategory(CategoryEntity categoryEntity);
    public void updateCategory(Long id, CategoryEntity categoryEntity);
    void softDeleteCategory(Long id);
    void restoreCategory(Long id);
}
