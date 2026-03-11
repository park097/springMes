package com.interview.mes.inventory.vo;

import lombok.Data;

@Data
public class InventoryTxnVO {

    private Long txnId;
    private String txnType;

    private Long itemId;
    private String warehouseCode;

    private int qty;

    private String refType;
    private Long refId;

    private String remark;
}