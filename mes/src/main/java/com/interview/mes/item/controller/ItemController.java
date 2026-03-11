package com.interview.mes.item.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.interview.mes.item.service.ItemService;
import com.interview.mes.item.vo.ItemVO;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @GetMapping
    public List<ItemVO> getItems() {
        return itemService.getItems();
    }

}