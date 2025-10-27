package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.CartItemEntity;
import ass.webfruithsf302.repository.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartItemServiceImpl implements CartItemService {
    @Autowired private CartItemRepository cartItemRepository;

    @Override
    public void addCartItem(CartItemEntity cartItemEntity) {
        cartItemRepository.save(cartItemEntity);
    }
}
