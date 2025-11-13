package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CategoryEntity;
import ass.webfruithsf302.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public void addCategory(CategoryEntity categoryEntity) {
        categoryRepository.save(categoryEntity);
    }

    @Override
    public List<CategoryEntity> getAllCategories() {
        return categoryRepository.findByDeletedFalse();
    }

    @Override
    public List<CategoryEntity> searchCategoriesByName(String name) {
        return categoryRepository.findByNameContainingIgnoreCaseAndDeletedFalse(name);
    }

    @Override
    public List<CategoryEntity> getAllCategoriesForManager() {
        // Cho manager: hiển thị tất cả categories (cả đã xóa và chưa xóa)
        return categoryRepository.findAll();
    }

    @Override
    public List<CategoryEntity> searchCategoriesByNameForManager(String name) {
        // Cho manager: tìm kiếm tất cả categories (cả đã xóa và chưa xóa)
        return categoryRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Long countCategories() {
        return categoryRepository.countByDeletedFalse();
    }

    @Override
    public CategoryEntity getCategoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteCategory(CategoryEntity categoryEntity) {
        categoryRepository.delete(categoryEntity);
    }

    @Override
    public void updateCategory(Long id, CategoryEntity categoryEntity) {
        CategoryEntity categoryEntity1 = categoryRepository.findById(id).orElse(null);
        if (categoryEntity1 != null) {
            categoryEntity1.setName(categoryEntity.getName());
            categoryEntity1.setDescription(categoryEntity.getDescription());
            categoryRepository.save(categoryEntity1);
        }
    }

    @Override
    public void softDeleteCategory(Long id) {
        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        category.setDeleted(true);
        categoryRepository.save(category);
    }

    @Override
    public void restoreCategory(Long id) {
        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        category.setDeleted(false);
        categoryRepository.save(category);
    }
}
