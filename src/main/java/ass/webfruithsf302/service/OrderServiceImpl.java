package ass.webfruithsf302.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.repository.OrderRepository;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository oderRepository;

    @Override
    public void addOrder(OrderEntity order) {
        oderRepository.save(order);
    }

    @Override
    public List<OrderEntity> getRecentOrdersByUser(UserEntity user, int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return oderRepository.findByUserOrderByOrderDateDesc(user, pageable);
    }

    @Override
    public List<OrderEntity> getAllOrdersByUser(UserEntity user) {
        return oderRepository.findByUserOrderByOrderDateDesc(user);
    }
}
