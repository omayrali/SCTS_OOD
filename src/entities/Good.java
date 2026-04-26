/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author Omayr
 */
public class Good {

    private int goodId;
    private String name;
    private float price;
    private int quantity;
    private String inspectionDate;
    private String inspectionResult;

    public Good(String name, float price, int quantity) {

        this.name = name;
        this.price = price;
        this.quantity = quantity;

    }

    public Good(int goodId) {
        this.goodId = goodId;
    }

    public int getGoodId() {
        return goodId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void requestGood(int goodId, int quantity) {
        if (this.goodId == goodId && this.quantity >= quantity) {
            this.quantity -= quantity;
        }
    }

    public int checkGoodAvailability(int goodId) {
        if (this.goodId == goodId) {
            return this.quantity;
        }
        return 0;
    }

    public void recordInspection(int goodId, String date, String result) {
        if (this.goodId == goodId) {
            this.inspectionDate = date;
            this.inspectionResult = result;
        }
    }

    public String getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(String inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    public String getInspectionResult() {
        return inspectionResult;
    }

    public void setInspectionResult(String inspectionResult) {
        this.inspectionResult = inspectionResult;
    }
}

