package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ProductEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    public void addProduct(ProductEntity productEntity);
    public List<ProductEntity> getAllProducts();
    public List<ProductEntity> searchProductsByName(String name);
    public Long countProducts();
    public void deleteProduct(long id);
    public ProductEntity getProductById(long id);
    public void updateProduct(long id, ProductEntity product);


}
