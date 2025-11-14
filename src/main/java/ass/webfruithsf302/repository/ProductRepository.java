package ass.webfruithsf302.repository;

import ass.webfruithsf302.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
    Page<ProductEntity> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

    Page<ProductEntity> findByCategoryId(Long categoryId, Pageable pageable);

    Page<ProductEntity> findByCategoryIdAndNameContainingIgnoreCase(Long categoryId, String keyword, Pageable pageable);

    // Các phương thức mới hỗ trợ xóa mềm
    Page<ProductEntity> findByDeletedFalse(Pageable pageable);
    Page<ProductEntity> findByDeletedFalseAndNameContainingIgnoreCase(String keyword, Pageable pageable);
    Page<ProductEntity> findByCategoryIdAndDeletedFalse(Long categoryId, Pageable pageable);
    Page<ProductEntity> findByCategoryIdAndDeletedFalseAndNameContainingIgnoreCase(Long categoryId, String keyword, Pageable pageable);
    Long countByDeletedFalse();
    @Query("SELECT p FROM ProductEntity p WHERE p.name LIKE %:keyword%")
    Page<ProductEntity> findAllByNameContainingIgnoreCase(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT p FROM ProductEntity p " +
            "WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<ProductEntity> search(@Param("keyword") String keyword, Pageable pageable);

}
