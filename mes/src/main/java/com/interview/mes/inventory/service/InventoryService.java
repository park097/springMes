package com.interview.mes.inventory.service;

public interface InventoryService {

    void inbound(Long itemId, String warehouseCode, int qty, String remark);

    void outbound(Long itemId, String warehouseCode, int qty, String remark);

}