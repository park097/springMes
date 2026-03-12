package com.interview.mes.inventory.mapper;

import java.util.List;

import com.interview.mes.inventory.vo.InventoryTxnVO;
import com.interview.mes.inventory.vo.InventoryVO;

public interface InventoryMapper {

    void decreaseInventory(Long itemId, String warehouseCode, Integer qty);

    void increaseInventory(Long itemId, String warehouseCode, Integer qty);

    void insertInventoryTxn(InventoryTxnVO vo);
    
    List<InventoryVO> selectInventoryList();

}