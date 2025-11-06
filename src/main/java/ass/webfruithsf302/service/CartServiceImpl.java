package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.entity.CartItemEntity;
import ass.webfruithsf302.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CartServiceImpl implements CartService {
    @Autowired
    CartRepository cartRepository;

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

}
