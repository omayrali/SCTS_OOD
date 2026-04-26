package entities;

import enums.BatchStatus;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Omayr
 */
public class Batch {

    private int batchId;
    private int quantityProduced;
    private String productionDate;
    private Manufacturer manufacturer;
    private BatchStatus status;

    public Batch(int batchId, int quantityProduced, String productionDate, Manufacturer manufacturer, BatchStatus status) {
        this.batchId = batchId;
        this.quantityProduced = quantityProduced;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.status = status;
    }

    public int getBatchId() {
        return batchId;
    }

    public int getQuantityProduced() {
        return quantityProduced;
    }

    public void setQuantityProduced(int batchId) {
        this.batchId = batchId;
    }

    public String getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(String productionDate) {
        this.productionDate = productionDate;
    }
    
    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    public BatchStatus getStatus() {
        return status;
    }

    public void setStatus(BatchStatus status) {
        this.status = status;
    }
    
    public void recordProductionEvent(int batchId){
        // TODO
    }
}
