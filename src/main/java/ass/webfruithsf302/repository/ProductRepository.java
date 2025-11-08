package ass.webfruithsf302.repository;

import ass.webfruithsf302.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
//    List<ProductEntity> findAllByNameContainingIgnoreCase(String name);
    Page<ProductEntity> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

}
