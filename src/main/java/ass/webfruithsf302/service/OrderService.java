package ass.webfruithsf302.service;


import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.OrderEntity;

@Service
public interface OrderService {
    public void addOrder(OrderEntity order);

}
