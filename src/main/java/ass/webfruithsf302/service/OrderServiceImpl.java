package ass.webfruithsf302.service;


import ass.webfruithsf302.entity.OrderItemEntity;
import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.repository.OrderItemRepository;
import ass.webfruithsf302.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.repository.OrderRepository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired private OrderRepository orderRepository;

    @Autowired private ProductRepository productRepository;

    @Autowired private OrderItemRepository orderItemRepository;

    @Override
    public void addOrder(OrderEntity order) {
        orderRepository.save(order);
    }

    @Override
    public long countPendingOrders() {
        return orderRepository.countByStatus("PENDING");
    }

    @Override
    public long countCanceledOrders() {
        return orderRepository.countByStatus("CANCELED");
    }

    @Override
    public BigDecimal getTotalRevenue() {
        return orderRepository.sumRevenue() == null ? BigDecimal.ZERO : orderRepository.sumRevenue();
    }


    @Override
    public Page<OrderEntity> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

    @Override
    public Page<OrderEntity> searchOrders(String keyword, Pageable pageable) {
        return orderRepository.findByUser_FullNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public long countOrders() {
        return orderRepository.count();
    }

    @Override
    public void updateStatus(Long orderId, String newStatus) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Chỉ cần gán trực tiếp String
        order.setStatus(newStatus);
        orderRepository.save(order);
    }

    @Override
    public OrderEntity getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
    }

    @Override
    @Transactional
    public void addProductToOrder(Long orderId, Long productId, int quantity) {
        OrderEntity order = getOrderById(orderId);
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Kiểm tra sản phẩm đã tồn tại trong đơn
        OrderItemEntity existingItem = order.getOrderItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst().orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
        } else {
            OrderItemEntity newItem = OrderItemEntity.builder()
                    .order(order)
                    .product(product)
                    .quantity(quantity)
                    .unitPrice(product.getPrice())
                    .build();
            order.getOrderItems().add(newItem);
        }

        // Cập nhật tổng tiền
        BigDecimal total = order.getOrderItems().stream()
                .map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalPrice(total);

        orderRepository.save(order);
    }

    @Override
    @Transactional
    public void removeProductFromOrder(Long orderItemId) {
        OrderItemEntity item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new RuntimeException("Order item not found"));

        OrderEntity order = item.getOrder();
        order.getOrderItems().remove(item);
        orderItemRepository.delete(item);

        // Cập nhật tổng tiền
        BigDecimal total = order.getOrderItems().stream()
                .map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalPrice(total);

        orderRepository.save(order);
    }

    public List<OrderEntity> getRecentOrdersByUser(UserEntity user, int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return orderRepository.findByUserOrderByOrderDateDesc(user, pageable);
    }

    @Override
    public List<OrderEntity> getAllOrdersByUser(UserEntity user) {
        return orderRepository.findByUserOrderByOrderDateDesc(user);
    }
}
