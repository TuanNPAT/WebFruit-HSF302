package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.InventoryEntity;

import java.util.List;

public interface InventoryService {
    public List<InventoryEntity> getAllInventories();
    public List<InventoryEntity> searchByProductName(String productName);
}
