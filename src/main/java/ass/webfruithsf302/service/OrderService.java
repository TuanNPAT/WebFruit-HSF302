package ass.webfruithsf302.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.entity.UserEntity;

import java.math.BigDecimal;
import java.util.List;

@Service
public interface OrderService {
    public void addOrder(OrderEntity order);

    Page<OrderEntity> getAllOrders(Pageable pageable);

    Page<OrderEntity> searchOrders(String keyword, Pageable pageable);

    long countOrders();

    void updateStatus(Long orderId, String newStatus);

    OrderEntity getOrderById(Long orderId);

    void addProductToOrder(Long orderId, Long productId, int quantity);

    void removeProductFromOrder(Long orderItemId);
    // Lấy danh sách đơn hàng gần đây của user (giới hạn số lượng)
    List<OrderEntity> getRecentOrdersByUser(UserEntity user, int limit);

    // Lấy tất cả đơn hàng của user
    List<OrderEntity> getAllOrdersByUser(UserEntity user);

    long countPendingOrders();
    long countCanceledOrders();
    BigDecimal getTotalRevenue();
}

