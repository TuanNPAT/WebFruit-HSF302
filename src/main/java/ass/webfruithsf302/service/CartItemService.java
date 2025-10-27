package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CartItemEntity;
import org.springframework.stereotype.Service;

@Service
public interface CartItemService {
    public void addCartItem(CartItemEntity cartItemEntity);
}
