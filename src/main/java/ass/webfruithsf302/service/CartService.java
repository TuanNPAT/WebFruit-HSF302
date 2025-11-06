package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CartEntity;
import org.springframework.stereotype.Service;

@Service
public interface CartService {
    public void addCart(CartEntity cartEntity);
    public CartEntity getCartByUserID(Long userID);
}
