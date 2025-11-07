package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.entity.CartItemEntity;
import ass.webfruithsf302.repository.CartItemRepository;
import ass.webfruithsf302.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {
    @Autowired
    CartRepository cartRepository;

    @Autowired
    CartItemRepository cartItemRepository;

    @Override
    public void addCart(CartEntity cartEntity) {
        cartRepository.save(cartEntity);
    }

    @Override
    public CartEntity getCartByUserID(Long userID) {
        return cartRepository.findByUserId(userID);
    }

    @Override
    public BigDecimal calculateTotalPrice(CartEntity cart) {
        if (cart == null || cart.getItems() == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal totalPrice = BigDecimal.ZERO;

        for (CartItemEntity item : cart.getItems()) {
            if (item.getUnitPrice() != null) {
                BigDecimal itemTotal = item.getUnitPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity()));
                totalPrice = totalPrice.add(itemTotal);
            }
        }

        return totalPrice;
    }

    @Override
    public void updateItemQuantity(long itemId, String action) {
        CartItemEntity item = cartItemRepository.findById(itemId).orElse(null);
        if (item != null) {
            if ("inc".equals(action)) {
                item.setQuantity(item.getQuantity() + 1);
            } else if ("dec".equals(action) && item.getQuantity() > 1) {
                item.setQuantity(item.getQuantity() - 1);
            }
            cartItemRepository.save(item);
        }
    }

}
