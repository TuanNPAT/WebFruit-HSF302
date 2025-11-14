package ass.webfruithsf302.service;


import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.entity.UserEntity;

import java.util.List;

@Service
public interface OrderService {
    public void addOrder(OrderEntity order);

    // Lấy danh sách đơn hàng gần đây của user (giới hạn số lượng)
    List<OrderEntity> getRecentOrdersByUser(UserEntity user, int limit);

    // Lấy tất cả đơn hàng của user
    List<OrderEntity> getAllOrdersByUser(UserEntity user);
}
