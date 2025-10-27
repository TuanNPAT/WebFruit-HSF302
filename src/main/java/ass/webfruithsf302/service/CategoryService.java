package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CategoryEntity;
import org.springframework.stereotype.Service;

@Service
public interface CategoryService {
    public void addCategory(CategoryEntity categoryEntity);
}
