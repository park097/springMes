package com.interview.mes.inventory.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.interview.mes.inventory.mapper.InventoryMapper;
import com.interview.mes.inventory.service.InventoryService;
import com.interview.mes.inventory.vo.InventoryTxnVO;
import com.interview.mes.inventory.vo.InventoryVO;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryMapper inventoryMapper;

    @Override
    public List<InventoryVO> getInventoryList() {
        return inventoryMapper.selectInventoryList();
    }

    @Override
    @Transactional
    public void inbound(Long itemId, String warehouseCode, int qty, String remark) {

        InventoryTxnVO txn = new InventoryTxnVO();

        txn.setTxnType("IN");
        txn.setItemId(itemId);
        txn.setWarehouseCode(warehouseCode);
        txn.setQty(qty);
        txn.setRemark(remark);

        // 1 재고 이력 저장
        inventoryMapper.insertInventoryTxn(txn);

        // 2 재고 증가
        inventoryMapper.increaseInventory(itemId, warehouseCode, qty);
    }

    @Override
    @Transactional
    public void outbound(Long itemId, String warehouseCode, int qty, String remark) {

        InventoryTxnVO txn = new InventoryTxnVO();

        txn.setTxnType("OUT");
        txn.setItemId(itemId);
        txn.setWarehouseCode(warehouseCode);
        txn.setQty(qty);
        txn.setRemark(remark);

        // 1 재고 이력 저장
        inventoryMapper.insertInventoryTxn(txn);

        // 2 재고 차감
        inventoryMapper.decreaseInventory(itemId, warehouseCode, qty);
    }
}