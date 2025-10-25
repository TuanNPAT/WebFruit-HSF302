package ass.webfruithsf302.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository oderRepository;

    @Override
    public void addOrder(OrderEntity order) {
        oderRepository.save(order);
    }
}
