package com.interview.mes.inventory.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.interview.mes.inventory.service.InventoryService;
import com.interview.mes.inventory.vo.InventoryVO;

@RestController
@RequestMapping("/api")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    /**
     * 입고
     */
    @PostMapping("/inbounds")
    public String inbound(
            @RequestParam Long itemId,
            @RequestParam String warehouseCode,
            @RequestParam int qty,
            @RequestParam(required = false) String remark
    ) {

        inventoryService.inbound(itemId, warehouseCode, qty, remark);

        return "OK";
    }

    /**
     * 출고
     */
    @PostMapping("/outbounds")
    public String outbound(
            @RequestParam Long itemId,
            @RequestParam String warehouseCode,
            @RequestParam int qty,
            @RequestParam(required = false) String remark
    ) {

        inventoryService.outbound(itemId, warehouseCode, qty, remark);

        return "OK";
    }

    /**
     * 재고 조회
     */
    @GetMapping("/inventories")
    public List<InventoryVO> getInventoryList() {

        return inventoryService.getInventoryList();
    }
}