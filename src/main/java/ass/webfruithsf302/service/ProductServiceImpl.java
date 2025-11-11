package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired private ProductRepository productRepository;

    @Override
    public void addProduct(ProductEntity productEntity) {
        productEntity.setDeleted(false); // Mặc định là chưa xóa
        productRepository.save(productEntity);
    }

    @Override
    public Page<ProductEntity> getAllProducts(Pageable pageable) {
        return productRepository.findByDeletedFalse(pageable);

    }

    @Override
    public Page<ProductEntity> searchProductsByName(String keyword, Pageable pageable) {
        return productRepository.findByDeletedFalseAndNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public Page<ProductEntity> getProductsByCategory(Long categoryId, Pageable pageable) {
        return productRepository.findByCategoryIdAndDeletedFalse(categoryId, pageable);
    }

    @Override
    public Page<ProductEntity> searchProductsByCategory(Long categoryId, String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return productRepository.findByCategoryIdAndDeletedFalse(categoryId, pageable);
        }
        return productRepository.findByCategoryIdAndDeletedFalseAndNameContainingIgnoreCase(categoryId, keyword.trim(), pageable);
    }


    @Override
    public Long countProducts() {
        return productRepository.countByDeletedFalse();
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
    @Override
    public void softDeleteProduct(Long id) {
        ProductEntity product = productRepository.findById(id).orElse(null);
        if (product != null) {
            product.setDeleted(true);
            productRepository.save(product);
        }
    }

    @Override
    public void restoreProduct(Long id) {
        ProductEntity product = productRepository.findById(id).orElse(null);
        if (product != null) {
            product.setDeleted(false);
            productRepository.save(product);
        }
    }

    // Các phương thức để quản lý tất cả sản phẩm (kể cả đã xóa)
    @Override
    public Page<ProductEntity> getAllProductsForManager(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public Page<ProductEntity> searchProductsByNameForManager(String keyword, Pageable pageable) {
        return productRepository.findAllByNameContainingIgnoreCase(keyword, pageable);
    }

    @Transactional
    public void deleteProduct(Long id) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.delete(product);
    }


}
