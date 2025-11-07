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
        return categoryRepository.findAll();
    }

    @Override
    public List<CategoryEntity> searchCategoriesByName(String name) {
        return categoryRepository.findAllByNameContainingIgnoreCase(name);
    }

    @Override
    public Long countCategories() {
        return categoryRepository.count();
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
}
