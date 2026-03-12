package com.interview.mes.inventory.service;

import java.util.List;

import com.interview.mes.inventory.vo.InventoryVO;

public interface InventoryService {

    void inbound(Long itemId, String warehouseCode, int qty, String remark);

    void outbound(Long itemId, String warehouseCode, int qty, String remark);
    
    List<InventoryVO> getInventoryList();

}