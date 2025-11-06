package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CartEntity;
import ass.webfruithsf302.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
