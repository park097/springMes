package com.interview.mes.production.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.interview.mes.production.service.ProductionResultService;
import com.interview.mes.production.vo.ProductionResultVO;

@RestController
@RequestMapping("/api/production-results")
public class ProductionResultController {

    private final ProductionResultService productionResultService;

    public ProductionResultController(
            ProductionResultService productionResultService) {

        this.productionResultService = productionResultService;
    }

    @PostMapping
    public String save(@RequestBody ProductionResultVO vo) {

        productionResultService.saveProductionResult(vo);

        return "OK";
    }
}