package ass.webfruithsf302.repository;

import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.entity.CartItemEntity;
import ass.webfruithsf302.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends JpaRepository<CartItemEntity,Long> {
    CartItemEntity findByCartAndProduct(CartEntity cart, ProductEntity product);
}
