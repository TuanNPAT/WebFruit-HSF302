package ass.webfruithsf302.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.entity.UserEntity;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    Page<OrderEntity> findByUser_FullNameContainingIgnoreCase(String fullName, Pageable pageable);


    // Lấy tất cả đơn hàng của user, sắp xếp theo ngày giảm dần
    List<OrderEntity> findByUserOrderByOrderDateDesc(UserEntity user);

    // Lấy n đơn hàng gần nhất của user
    List<OrderEntity> findByUserOrderByOrderDateDesc(UserEntity user, Pageable pageable);

    @Query("SELECT SUM(o.totalPrice) FROM OrderEntity o WHERE o.status = 'FINISHED'")
    BigDecimal sumRevenue();

    long countByStatus(String status);


}
