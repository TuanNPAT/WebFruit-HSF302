package ass.webfruithsf302.service;

import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.OrderItemEntity;

@Service
public interface OrderItemService {
    public void addOderItem(OrderItemEntity orderItem);
}
