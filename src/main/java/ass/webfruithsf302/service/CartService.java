package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CartEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public interface CartService {
    public void addCart(CartEntity cartEntity);
    public CartEntity getCartByUserID(Long userID);
    public BigDecimal calculateTotalPrice(CartEntity cart);
    public void updateItemQuantity(long itemId, String action);
}
