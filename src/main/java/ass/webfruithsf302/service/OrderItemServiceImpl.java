package ass.webfruithsf302.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.OrderItemEntity;
import ass.webfruithsf302.repository.OrderItemRepository;

@Service
public class OrderItemServiceImpl implements OrderItemService {
    @Autowired private OrderItemRepository orderItemRepository;

    @Override
    public void addOderItem(OrderItemEntity orderItem) {
        orderItemRepository.save(orderItem);
    }
}
