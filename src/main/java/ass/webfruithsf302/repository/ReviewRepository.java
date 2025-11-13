package ass.webfruithsf302.repository;

import ass.webfruithsf302.entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {


    // Soft delete version
    @Query("SELECT r FROM ReviewEntity r WHERE r.product.id = :productId AND r.user.deleted = false ORDER BY r.createdAt DESC")
    List<ReviewEntity> findActiveByProductIdOrderByCreatedAtDesc(@Param("productId") Long productId);

    @Query("SELECT COUNT(r) FROM ReviewEntity r WHERE r.product.id = :productId AND r.user.deleted = false")
    Long countActiveByProductId(@Param("productId") Long productId);

    @Query("SELECT AVG(r.rating) FROM ReviewEntity r WHERE r.product.id = :productId AND r.user.deleted = false")
    Double avgRatingActiveByProductId(@Param("productId") Long productId);
}