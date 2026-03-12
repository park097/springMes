package com.interview.mes.inventory.vo;

public class InventoryVO {

    private Long itemId;
    private String itemCode;
    private String itemName;

    private String warehouseCode;

    private Integer qty;

    private Integer safetyStock;

    private String shortageYn;

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getWarehouseCode() {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode) {
        this.warehouseCode = warehouseCode;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = qty;
    }

    public Integer getSafetyStock() {
        return safetyStock;
    }

    public void setSafetyStock(Integer safetyStock) {
        this.safetyStock = safetyStock;
    }

    public String getShortageYn() {
        return shortageYn;
    }

    public void setShortageYn(String shortageYn) {
        this.shortageYn = shortageYn;
    }
}