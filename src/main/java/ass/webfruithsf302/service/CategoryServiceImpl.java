package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CategoryEntity;
import ass.webfruithsf302.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public void addCategory(CategoryEntity categoryEntity) {
        categoryRepository.save(categoryEntity);
    }
}
