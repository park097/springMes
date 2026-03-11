package com.interview.mes.inventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.interview.mes.inventory.service.InventoryService;

@RestController
@RequestMapping("/api")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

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
}