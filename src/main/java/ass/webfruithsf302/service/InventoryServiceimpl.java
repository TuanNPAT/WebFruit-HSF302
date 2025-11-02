package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.InventoryEntity;
import ass.webfruithsf302.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryServiceimpl implements InventoryService {
    @Autowired private InventoryRepository inventoryRepository;

    @Override
    public List<InventoryEntity> getAllInventories() {
        return inventoryRepository.findAll();
    }

    @Override
    public List<InventoryEntity> searchByProductName(String productName) {
        return inventoryRepository.findByProduct_NameContaining(productName);
    }
}
