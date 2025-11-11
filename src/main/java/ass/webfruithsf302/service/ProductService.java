package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {
     void addProduct(ProductEntity productEntity);
     Page<ProductEntity> getAllProducts(Pageable pageable);
     Page<ProductEntity> searchProductsByName(String keyword, Pageable pageable);
     Page<ProductEntity> getProductsByCategory(Long categoryId, Pageable pageable);
     Page<ProductEntity> searchProductsByCategory(Long categoryId, String keyword, Pageable pageable);
     Long countProducts();
     void deleteProduct(long id);
     ProductEntity getProductById(long id);
     void updateProduct(long id, ProductEntity product);
     void softDeleteProduct(Long id);
     void restoreProduct(Long id);
     Page<ProductEntity> getAllProductsForManager(Pageable pageable);
     Page<ProductEntity> searchProductsByNameForManager(String keyword, Pageable pageable);


}
