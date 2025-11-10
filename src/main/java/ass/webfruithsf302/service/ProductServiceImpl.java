package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    public Page<ProductEntity> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);

    }

    @Override
    public Page<ProductEntity> searchProductsByName(String keyword, Pageable pageable) {
        return productRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public Page<ProductEntity> getProductsByCategory(Long categoryId, Pageable pageable) {
        return productRepository.findByCategoryId(categoryId, pageable);
    }

    @Override
    public Page<ProductEntity> searchProductsByCategory(Long categoryId, String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return productRepository.findByCategoryId(categoryId, pageable);
        }
        return productRepository.findByCategoryIdAndNameContainingIgnoreCase(categoryId, keyword.trim(), pageable);
    }


    @Override
    public Long countProducts() {
        return productRepository.count();
    }

    @Override
    public void deleteProduct(long id) {
        productRepository.deleteById(id);
    }

    @Override
    public ProductEntity getProductById(long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public void updateProduct(long id, ProductEntity product) {
        ProductEntity productEntity = productRepository.findById(id).orElse(null);
        if (productEntity != null) {
            productEntity.setName(product.getName());
            productEntity.setDescription(product.getDescription());
            productEntity.setPrice(product.getPrice());
            productEntity.setStock(product.getStock());
            productEntity.setImageURL(product.getImageURL());
            productEntity.setCategory(product.getCategory());
            productRepository.save(productEntity);
        }
    }

}
