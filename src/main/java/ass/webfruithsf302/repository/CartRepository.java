package ass.webfruithsf302.repository;

import ass.webfruithsf302.entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<CartEntity,Long> {
    public CartEntity findByUserId(Long userId);
}
