package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.entity.CartItemEntity;
import ass.webfruithsf302.entity.ProductEntity;
import ass.webfruithsf302.repository.CartItemRepository;
import ass.webfruithsf302.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartItemServiceImpl implements CartItemService {
    @Autowired private CartItemRepository cartItemRepository;
    @Autowired
    private CartRepository cartRepository;

    @Override
    public void addCartItem(CartItemEntity cartItemEntity) {
        cartItemRepository.save(cartItemEntity);
    }

    @Override
    public void removeCartItem(CartEntity cart, CartItemEntity item) {
        cart.getItems().remove(item);
        cartItemRepository.delete(item);
        cartRepository.save(cart);
    }

    @Override
    public CartItemEntity getCartItem(Long itemId) {
        return cartItemRepository.findById(itemId).orElse(null);
    }

    @Override
    public CartItemEntity getCartItemByCartAndProduct(CartEntity cart, ProductEntity product) {
        return cartItemRepository.findByCartAndProduct(cart, product);
    }
}
