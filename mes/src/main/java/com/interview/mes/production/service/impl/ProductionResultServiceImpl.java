package com.interview.mes.production.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.interview.mes.inventory.mapper.InventoryMapper;
import com.interview.mes.inventory.vo.InventoryTxnVO;
import com.interview.mes.production.mapper.ProductionResultMapper;
import com.interview.mes.production.service.ProductionResultService;
import com.interview.mes.production.vo.ProductionResultVO;

@Service
public class ProductionResultServiceImpl implements ProductionResultService {

    private final ProductionResultMapper productionResultMapper;
    private final InventoryMapper inventoryMapper;

    public ProductionResultServiceImpl(
            ProductionResultMapper productionResultMapper,
            InventoryMapper inventoryMapper) {

        this.productionResultMapper = productionResultMapper;
        this.inventoryMapper = inventoryMapper;
    }

    @Override
    @Transactional
    public void saveProductionResult(ProductionResultVO vo) {

        // 1️⃣ 생산실적 저장
        productionResultMapper.insertProductionResult(vo);


        // 2️⃣ 원자재 재고 차감
        inventoryMapper.decreaseInventory(
                vo.getMaterialItemId(),
                vo.getWarehouseCode(),
                vo.getInputQty()
        );


        // 3️⃣ 원자재 차감 이력 저장
        InventoryTxnVO materialTxn = new InventoryTxnVO();
        materialTxn.setTxnType("PROD_OUT");
        materialTxn.setItemId(vo.getMaterialItemId());
        materialTxn.setWarehouseCode(vo.getWarehouseCode());
        materialTxn.setQty(vo.getInputQty());
        materialTxn.setRefType("PRODUCTION");
        materialTxn.setRefId(vo.getOrderId());

        inventoryMapper.insertInventoryTxn(materialTxn);


        // 4️⃣ 완제품 재고 증가
        inventoryMapper.increaseInventory(
                vo.getItemId(),
                vo.getWarehouseCode(),
                vo.getGoodQty()
        );


        // 5️⃣ 완제품 증가 이력 저장
        InventoryTxnVO productTxn = new InventoryTxnVO();
        productTxn.setTxnType("PROD_IN");
        productTxn.setItemId(vo.getItemId());
        productTxn.setWarehouseCode(vo.getWarehouseCode());
        productTxn.setQty(vo.getGoodQty());
        productTxn.setRefType("PRODUCTION");
        productTxn.setRefId(vo.getOrderId());

        inventoryMapper.insertInventoryTxn(productTxn);
    }
}