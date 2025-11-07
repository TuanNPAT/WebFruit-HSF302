package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.entity.CartItemEntity;
import ass.webfruithsf302.entity.ProductEntity;
import org.springframework.stereotype.Service;

@Service
public interface CartItemService {
    public void addCartItem(CartItemEntity cartItemEntity);
    void removeCartItem(CartEntity cart, CartItemEntity item);
    CartItemEntity getCartItem(Long itemId);
    CartItemEntity getCartItemByCartAndProduct(CartEntity cart, ProductEntity product);
}
