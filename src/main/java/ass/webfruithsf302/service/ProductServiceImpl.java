package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired private ProductRepository productRepository;

    @Override
    public void addProduct(ProductEntity productEntity) {
        productRepository.save(productEntity);
    }

    @Override
    public List<ProductEntity> getAllProducts() {
        return productRepository.findAll();
    }
}
