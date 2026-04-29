package entities;

import enums.BatchStatus;

public class Batch {

    private int batchId;
    private int quantityProduced;
    private String productionDate;
    private Manufacturer manufacturer;
    private BatchStatus status;

    public Batch() {
        this.batchId = 0;
        this.quantityProduced = 0;
        this.productionDate = "";
        this.manufacturer = new Manufacturer();
        this.status = BatchStatus.PENDING;
    }

    public Batch(int batchId) {
        this.batchId = batchId;
        this.quantityProduced = 0;
        this.productionDate = "";
        this.manufacturer = new Manufacturer();
        this.status = BatchStatus.PENDING;
    }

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

    public void setQuantityProduced(int quantityProduced) {
        this.quantityProduced = quantityProduced;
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

    public void recordProductionEvent(int batchId) {
        System.out.println(batchId);
    }
}
