package ass.webfruithsf302.repository;

import ass.webfruithsf302.entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {

    List<ReviewEntity> findByProductIdOrderByCreatedAtDesc(Long productId);

    Long countByProductId(Long productId);
}