package com.interview.mes.inventory.mapper;

import com.interview.mes.inventory.vo.InventoryTxnVO;

public interface InventoryMapper {

    void decreaseInventory(Long itemId, String warehouseCode, Integer qty);

    void increaseInventory(Long itemId, String warehouseCode, Integer qty);

    void insertInventoryTxn(InventoryTxnVO vo);

}