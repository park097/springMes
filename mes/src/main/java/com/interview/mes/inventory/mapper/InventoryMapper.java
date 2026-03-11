package com.interview.mes.inventory.mapper;

import com.interview.mes.inventory.vo.InventoryTxnVO;

public interface InventoryMapper {

    void insertInventoryTxn(InventoryTxnVO txn);

    void increaseInventory(Long itemId, String warehouseCode, int qty);

    void decreaseInventory(Long itemId, String warehouseCode, int qty);
}