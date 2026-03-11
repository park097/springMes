package com.interview.mes.inventory.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.interview.mes.inventory.mapper.InventoryMapper;
import com.interview.mes.inventory.service.InventoryService;
import com.interview.mes.inventory.vo.InventoryTxnVO;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryMapper inventoryMapper;

    @Override
    public void inbound(Long itemId, String warehouseCode, int qty, String remark) {

        InventoryTxnVO txn = new InventoryTxnVO();

        txn.setTxnType("IN");
        txn.setItemId(itemId);
        txn.setWarehouseCode(warehouseCode);
        txn.setQty(qty);
        txn.setRemark(remark);

        // 1 이력 저장
        inventoryMapper.insertInventoryTxn(txn);

        // 2 재고 증가
        inventoryMapper.increaseInventory(itemId, warehouseCode, qty);
    }

    @Override
    public void outbound(Long itemId, String warehouseCode, int qty, String remark) {

        InventoryTxnVO txn = new InventoryTxnVO();

        txn.setTxnType("OUT");
        txn.setItemId(itemId);
        txn.setWarehouseCode(warehouseCode);
        txn.setQty(qty);
        txn.setRemark(remark);

        // 1 이력 저장
        inventoryMapper.insertInventoryTxn(txn);

        // 2 재고 차감
        inventoryMapper.decreaseInventory(itemId, warehouseCode, qty);
    }

}