package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ProductEntity;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {
    public void addProduct(ProductEntity productEntity);
}
